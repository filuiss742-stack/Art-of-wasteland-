#!/usr/bin/env python3
"""Copy enhanced Wasteland images into Android assets, preserving relative paths."""
from pathlib import Path
import argparse, json, shutil
EXTS={".png",".jpg",".jpeg",".webp",".bmp"}
def main():
    ap=argparse.ArgumentParser()
    ap.add_argument("source",type=Path)
    ap.add_argument("destination",type=Path)
    a=ap.parse_args()
    if not a.source.is_dir(): raise SystemExit(f"Missing enhanced texture directory: {a.source}")
    if a.destination.exists(): shutil.rmtree(a.destination)
    a.destination.mkdir(parents=True)
    files=[]
    for src in sorted(a.source.rglob("*")):
        if src.is_file() and src.suffix.lower() in EXTS:
            dst=a.destination/src.relative_to(a.source)
            dst.parent.mkdir(parents=True,exist_ok=True)
            shutil.copy2(src,dst)
            files.append({"path":str(dst.relative_to(a.destination)),"bytes":dst.stat().st_size})
    if not files: raise SystemExit("No enhanced image assets found; refusing to build without game textures.")
    (a.destination/"asset-index.json").write_text(json.dumps(files,indent=2),encoding="utf-8")
    print(f"Packaged {len(files)} enhanced textures into {a.destination}")
if __name__=="__main__": main()
