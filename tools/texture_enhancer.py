#!/usr/bin/env python3
"""Batch enhance Wasteland game textures without overwriting source files.

Default mode is conservative and deterministic. Pixel-art-like images are
upscaled with nearest-neighbour; other images use Lanczos + mild sharpening.
Transparency is preserved. Originals are never modified.
"""
from __future__ import annotations
import argparse, csv, json, math, sys
from pathlib import Path
from PIL import Image, ImageFilter, ImageEnhance, ImageStat

EXTS={".png",".jpg",".jpeg",".webp",".bmp",".tif",".tiff"}

def looks_pixel_art(im: Image.Image) -> bool:
    im=im.convert("RGBA")
    w,h=im.size
    if min(w,h)>256: return False
    sample=im.resize((min(w,96),min(h,96)),Image.Resampling.NEAREST).convert("RGB")
    colors=sample.getcolors(maxcolors=20000)
    if colors is None or len(colors)>180: return False
    # Pixel art tends to have a limited palette and large flat colour regions.
    return len(colors)<100

def enhance(src: Path, dst: Path, scale: int, method: str, sharpen: float,
            contrast: float, saturation: float) -> dict:
    with Image.open(src) as opened:
        original_mode=opened.mode
        im=opened.copy()
    im.load()
    w,h=im.size
    alpha=im.getchannel("A") if "A" in im.getbands() else None
    base=im.convert("RGB") if alpha else im.convert("RGB")
    pixel=method=="auto" and looks_pixel_art(im)
    chosen="nearest" if pixel else ("lanczos" if method=="auto" else method)
    resampling=Image.Resampling.NEAREST if chosen=="nearest" else Image.Resampling.LANCZOS
    target=(w*scale,h*scale)
    base=base.resize(target,resampling)
    if chosen!="nearest":
        if contrast!=1: base=ImageEnhance.Contrast(base).enhance(contrast)
        if saturation!=1: base=ImageEnhance.Color(base).enhance(saturation)
        if sharpen>0:
            base=base.filter(ImageFilter.UnsharpMask(radius=max(1,scale),percent=int(90*sharpen),threshold=3))
    if alpha:
        alpha=alpha.resize(target,Image.Resampling.NEAREST if pixel else Image.Resampling.LANCZOS)
        base.putalpha(alpha)
    dst.parent.mkdir(parents=True,exist_ok=True)
    fmt=Image.registered_extensions().get(dst.suffix.lower())
    save_kwargs={}
    if dst.suffix.lower()==".png": save_kwargs={"optimize":True}
    elif dst.suffix.lower() in {".jpg",".jpeg"}: save_kwargs={"quality":95,"subsampling":0}
    elif dst.suffix.lower()==".webp": save_kwargs={"quality":95,"method":6}
    base.save(dst,format=fmt,**save_kwargs)
    return {"source":str(src),"output":str(dst),"width_before":w,"height_before":h,
            "width_after":target[0],"height_after":target[1],"mode_before":original_mode,
            "method":chosen,"alpha_preserved":bool(alpha)}

def main():
    ap=argparse.ArgumentParser(description=__doc__)
    ap.add_argument("input",type=Path,help="Folder with extracted original textures")
    ap.add_argument("output",type=Path,help="Separate output folder; never use the input folder")
    ap.add_argument("--scale",type=int,choices=(2,3,4),default=4)
    ap.add_argument("--method",choices=("auto","lanczos","nearest"),default="auto")
    ap.add_argument("--sharpen",type=float,default=0.8)
    ap.add_argument("--contrast",type=float,default=1.03)
    ap.add_argument("--saturation",type=float,default=1.02)
    ap.add_argument("--dry-run",action="store_true")
    args=ap.parse_args()
    src=args.input.resolve(); out=args.output.resolve()
    if not src.is_dir(): ap.error(f"Input folder does not exist: {src}")
    if src==out or src in out.parents: ap.error("Output must be separate and outside the input folder.")
    files=sorted(p for p in src.rglob("*") if p.is_file() and p.suffix.lower() in EXTS)
    if not files: ap.error("No supported image files found.")
    results=[]; errors=[]
    for path in files:
        rel=path.relative_to(src); dest=out/rel
        if args.dry_run:
            results.append({"source":str(path),"output":str(dest),"status":"planned"})
            print(f"[PLAN] {rel}")
            continue
        try:
            row=enhance(path,dest,args.scale,args.method,args.sharpen,args.contrast,args.saturation)
            row["status"]="ok";results.append(row)
            print(f"[OK] {rel}: {row['width_before']}x{row['height_before']} -> {row['width_after']}x{row['height_after']} ({row['method']})")
        except Exception as exc:
            errors.append({"source":str(path),"error":str(exc)})
            print(f"[ERROR] {rel}: {exc}",file=sys.stderr)
    out.mkdir(parents=True,exist_ok=True)
    (out/"texture-enhancement-report.json").write_text(json.dumps({"scale":args.scale,"method":args.method,"processed":len(results),"errors":errors,"files":results},ensure_ascii=False,indent=2),encoding="utf-8")
    print(f"\nProcessed: {len(results)} | errors: {len(errors)} | output: {out}")
    if errors: raise SystemExit(2)

if __name__=="__main__": main()
