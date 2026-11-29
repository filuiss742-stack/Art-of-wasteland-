#!/usr/bin/env python3
"""Extract image resources from a Java ME JAR, including nested ZIP/JAR archives."""
from __future__ import annotations
import argparse, io, json, re, zipfile
from pathlib import Path
from PIL import Image

IMAGE_EXT = {
    "PNG": ".png", "JPEG": ".jpg", "WEBP": ".webp", "BMP": ".bmp",
    "GIF": ".gif", "TIFF": ".tiff", "TGA": ".tga"
}

def safe_name(name: str) -> Path:
    parts = [re.sub(r"[^A-Za-z0-9._-]+", "_", p) for p in name.replace("\\", "/").split("/") if p not in ("", ".", "..")]
    return Path(*parts) if parts else Path("unnamed")

def extract_zip(data: bytes, prefix: str, out: Path, report: dict, depth: int = 0):
    if depth > 3:
        return
    try:
        z = zipfile.ZipFile(io.BytesIO(data))
    except Exception:
        return
    with z:
        for info in z.infolist():
            if info.is_dir() or info.file_size > 100 * 1024 * 1024:
                continue
            try:
                blob = z.read(info)
            except Exception as exc:
                report["errors"].append({"entry": prefix + info.filename, "error": str(exc)})
                continue
            entry = prefix + info.filename
            report["entries"].append({"entry": entry, "bytes": len(blob), "extension": Path(info.filename).suffix.lower()})
            if blob.startswith(b"PK\x03\x04"):
                extract_zip(blob, entry + "!/", out, report, depth + 1)
            try:
                im = Image.open(io.BytesIO(blob))
                fmt = (im.format or "").upper()
                im.verify()
                ext = Path(info.filename).suffix.lower()
                if ext not in {".png", ".jpg", ".jpeg", ".webp", ".bmp", ".gif", ".tif", ".tiff", ".tga"}:
                    ext = IMAGE_EXT.get(fmt, ".png")
                rel = safe_name(entry)
                rel = rel.with_suffix(ext)
                dest = out / rel
                if dest.exists():
                    dest = dest.with_name(dest.stem + "_" + str(len(report["images"])) + dest.suffix)
                dest.parent.mkdir(parents=True, exist_ok=True)
                dest.write_bytes(blob)
                report["images"].append({"entry": entry, "file": str(dest.relative_to(out)), "format": fmt, "bytes": len(blob)})
            except Exception:
                report["non_images_scanned"] += 1

def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("jar", type=Path)
    ap.add_argument("output", type=Path)
    args = ap.parse_args()
    args.output.mkdir(parents=True, exist_ok=True)
    report = {"archive": args.jar.name, "images": [], "entries": [], "errors": [], "non_images_scanned": 0}
    extract_zip(args.jar.read_bytes(), "", args.output, report)
    (args.output / "archive-extraction-report.json").write_text(json.dumps(report, ensure_ascii=False, indent=2), encoding="utf-8")
    print(f"{args.jar.name}: extracted {len(report['images'])} images; scanned {report['non_images_scanned']} non-image entries; errors {len(report['errors'])}")
    if not report["images"]:
        raise SystemExit("No image resources found in archive.")

if __name__ == "__main__":
    main()
