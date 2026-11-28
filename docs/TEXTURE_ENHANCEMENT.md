# Texture enhancement pipeline

## What it does
- Recursively scans extracted image assets (PNG/JPEG/WebP/BMP/TIFF).
- Writes enhanced copies into a separate output tree; never overwrites originals.
- Preserves transparency and relative folder structure.
- Auto-detects small limited-palette/pixel-art-like images and uses nearest-neighbour scaling to avoid blur.
- Other art uses Lanczos upscale and restrained sharpening/contrast.
- Produces a JSON report with dimensions, method, and errors.

This is a deterministic enhancement pass, not generative AI super-resolution: it cannot recover detail that was never present in the source. For a later AI pass, use a reviewed Real-ESRGAN model on selected non-pixel-art assets, then compare against originals before shipping.

## Run
Python 3.10+:
```bash
python -m pip install -r tools/texture-enhancer-requirements.txt
python tools/texture_enhancer.py extracted-textures enhanced-textures --scale 4 --method auto
```

Preview file selection first:
```bash
python tools/texture_enhancer.py extracted-textures enhanced-textures --dry-run
```

Do not feed the output folder back into the input folder. Review the generated report and inspect representative UI, robot, building, and terrain images before replacing runtime assets.
