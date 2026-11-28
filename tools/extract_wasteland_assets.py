#!/usr/bin/env python3
"""Extract Wasteland's length-prefixed graphics/file.dat image bundle from the original JAR."""
from __future__ import annotations
import argparse, json, re, zipfile
from pathlib import Path
from PIL import Image

def main():
    ap=argparse.ArgumentParser()
    ap.add_argument("jar",type=Path)
    ap.add_argument("decompiled_source",type=Path,help="reference/decompiled/c.java")
    ap.add_argument("output",type=Path)
    args=ap.parse_args()
    with zipfile.ZipFile(args.jar) as z:
        names=set(z.namelist())
        source=z.read("graphics/file.dat")
        direct=[]
        for name in sorted(names):
            if Path(name).suffix.lower() in {".png",".jpg",".jpeg",".webp",".bmp",".tif",".tiff"}:
                dest=args.output/"direct"/Path(name).name
                dest.parent.mkdir(parents=True,exist_ok=True)
                dest.write_bytes(z.read(name))
                direct.append(str(dest))
    text=args.decompiled_source.read_text(encoding="utf-8",errors="replace")
    index_names={}
    for m in re.finditer(r'this[.]a[\\[](?P<idx>\\d+)[\\]]\\s*=\\s*Image[.]createImage[(][(]String[)]"/graphics/(?P<name>[^"]+)"[)]',text):
        index_names[int(m.group("idx"))]=Path(m.group("name")).name
    # d.T is the exact image-index lookup table used by the original loader.
    d_source=args.decompiled_source.with_name("d.java").read_text(encoding="utf-8",errors="replace")
    match=re.search(r'static final short[[]] T = new short[[]]{([^}]+)}',d_source)
    if not match:
        raise SystemExit("Could not locate d.T image index table; refusing to guess bundle ordering.")
    indices=[int(x.strip()) for x in match.group(1).split(",")]
    out=args.output/"bundle"
    out.mkdir(parents=True,exist_ok=True)
    offset=0; records=[]; errors=[]
    for ordinal,index in enumerate(indices):
        if offset>=len(source): errors.append({"record":ordinal,"error":"unexpected end of file"}); break
        first=source[offset]; offset+=1
        if first==255: break
        if offset>=len(source): errors.append({"record":ordinal,"error":"truncated length"}); break
        length=(first<<8)|source[offset]; offset+=1
        if length<=0 or offset+length>len(source):
            errors.append({"record":ordinal,"error":f"invalid record length {length}"}); break
        payload=source[offset:offset+length]; offset+=length
        filename=index_names.get(index,f"image_index_{index:03d}.png")
        dest=out/f"{ordinal:02d}_{filename}"
        try:
            dest.write_bytes(payload)
            with Image.open(dest) as im:
                im.verify()
            records.append({"ordinal":ordinal,"image_index":index,"name":filename,"bytes":length,"file":str(dest)})
        except Exception as exc:
            dest.unlink(missing_ok=True)
            errors.append({"record":ordinal,"image_index":index,"name":filename,"error":str(exc)})
    report={"bundle_bytes":len(source),"bytes_consumed":offset,"direct_images":direct,"bundle_images":records,"errors":errors}
    (args.output/"extraction-report.json").write_text(json.dumps(report,ensure_ascii=False,indent=2),encoding="utf-8")
    print(f"Direct images: {len(direct)} | bundle images: {len(records)} | errors: {len(errors)} | bytes consumed: {offset}/{len(source)}")
    if not records and not direct: raise SystemExit("No valid images extracted.")
    if errors: raise SystemExit(2)
if __name__=="__main__": main()
