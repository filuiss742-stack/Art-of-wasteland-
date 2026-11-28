#!/usr/bin/env python3
"""Extract image resources from the two supplied J2ME game archives.

Keeps original archive paths, recovers PNG streams embedded in proprietary
resource containers, and writes a deterministic catalog for the game build.
"""
from pathlib import Path
from zipfile import ZipFile
import hashlib, json, struct

SOURCES = {
    "wasteland": Path("wasteland_228479.jar"),
    "aow2": Path("s40.kiev.ua_3015_aow21_nokia_6131.jar"),
}
OUT = Path("build/assets/original")
PNG = b"\x89PNG\r\n\x1a\n"
JPEG = b"\xff\xd8\xff"

def safe_name(value):
    return "".join(c if c.isalnum() or c in "._-" else "_" for c in value)

def valid_png(data, offset):
    if data[offset:offset+8] != PNG or offset+24 > len(data):
        return False
    length = struct.unpack(">I", data[offset+8:offset+12])[0]
    return data[offset+12:offset+16] == b"IHDR" and 0 < length <= 100000

def main():
    OUT.mkdir(parents=True, exist_ok=True)
    catalog=[]
    for game, jar in SOURCES.items():
        if not jar.exists():
            raise SystemExit(f"Missing source archive: {jar}")
        with ZipFile(jar) as archive:
            for info in sorted(archive.infolist(), key=lambda x:x.filename):
                if info.is_dir():
                    continue
                raw=archive.read(info)
                lower=info.filename.lower()
                candidates=[]
                if lower.endswith((".png",".jpg",".jpeg")):
                    candidates=[(0,raw,"native")]
                else:
                    start=0
                    while True:
                        pos=raw.find(PNG,start)
                        if pos<0: break
                        if valid_png(raw,pos):
                            candidates.append((pos,raw[pos:],"embedded-png"))
                        start=pos+8
                for n,(offset,data,kind) in enumerate(candidates):
                    suffix=".png" if data.startswith(PNG) else ".jpg"
                    rel=f"{game}/{safe_name(info.filename)}"
                    if n: rel+=f".embedded-{n}"
                    rel+=suffix
                    target=OUT/rel
                    target.parent.mkdir(parents=True,exist_ok=True)
                    target.write_bytes(data)
                    catalog.append({
                        "game":game,"archive_entry":info.filename,"file":rel,
                        "kind":kind,"offset":offset,"bytes":len(data),
                        "sha256":hashlib.sha256(data).hexdigest()
                    })
    (OUT/"catalog.json").write_text(json.dumps(catalog,indent=2),encoding="utf-8")
    print(f"ORIGINAL_IMAGE_ASSETS={len(catalog)}")
    for row in catalog:
        print(f'{row["game"]}\t{row["archive_entry"]}\t{row["file"]}\t{row["bytes"]}')

if __name__=="__main__":
    main()
