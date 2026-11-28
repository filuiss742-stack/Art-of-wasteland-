#!/usr/bin/env bash
set -euo pipefail

ROOT="$(cd "$(dirname "$0")/.." && pwd)"
J2ME_DIR="/tmp/j2me-loader"
JAR="$ROOT/reference/wasteland-original.jar"

test -s "$JAR"
jar tf "$JAR" | grep -qx 'Wasteland.class'
jar tf "$JAR" | grep -qx 'graphics/file.dat'

rm -rf "$J2ME_DIR"
git clone --depth 1 --recurse-submodules https://github.com/nikita36078/J2ME-Loader.git "$J2ME_DIR"
mkdir -p "$J2ME_DIR/app/libs" "$J2ME_DIR/app/src/midlet/resources"
cp "$JAR" "$J2ME_DIR/app/libs/wasteland-original.jar"
cp "$ROOT/tools/WastelandControls.java" "$J2ME_DIR/app/src/main/java/javax/microedition/lcdui/keyboard/WastelandControls.java"

# Preserve every original game resource byte-for-byte; class files are supplied by the JAR dependency.
unzip -oq "$JAR" -d "$J2ME_DIR/app/src/midlet/resources" -x '*.class' 'META-INF/*'
mkdir -p "$J2ME_DIR/app/src/midlet/resources/MIDLET-META-INF"
cat > "$J2ME_DIR/app/src/midlet/resources/MIDLET-META-INF/MANIFEST.MF" <<'EOF'
Manifest-Version: 1.0
MIDlet-1: Wasteland Phase One, , Wasteland
MIDlet-Name: Wasteland Phase One
MIDlet-Vendor: Original Java ME release
MIDlet-Version: 1.0
MicroEdition-Configuration: CLDC-1.0
MicroEdition-Profile: MIDP-2.0
EOF

python3 - "$J2ME_DIR" <<'PY'
from pathlib import Path
import sys

root = Path(sys.argv[1])
gradle = root / "app/build.gradle"
text = gradle.read_text()
marker = "dependencies {"
if "wasteland-original.jar" not in text:
    pos = text.rfind("\n}")
    if pos < 0:
        raise SystemExit("Could not locate dependencies block end in app/build.gradle")
    text = text[:pos] + "\n    implementation files('libs/wasteland-original.jar')\n" + text[pos:]
    gradle.write_text(text)

loader = root / "app/src/main/java/javax/microedition/shell/MicroLoader.java"
text = loader.read_text()
text = text.replace("import javax.microedition.lcdui.keyboard.VirtualKeyboard;", "import javax.microedition.lcdui.keyboard.VirtualKeyboard;" + chr(10) + "import javax.microedition.lcdui.keyboard.WastelandControls;")
old = """\t\tthis.params = ProfilesManager.loadConfig(config);
\t\tif (params == null) {
\t\t\treturn false;
\t\t}"""
new = """\t\tthis.params = ProfilesManager.loadConfig(config);
\t\tif (params == null) {
\t\t\tif (BuildConfig.FULL_EMULATOR) return false;
\t\t\tif (!config.exists() && !config.mkdirs()) throw new IllegalStateException("Can't create default Wasteland profile");
\t\t\tparams = new ProfileModel(config);
\t\t\tparams.orientation = 3;
\t\t\tparams.screenWidth = 320;
\t\t\tparams.screenHeight = 240;
\t\t\tparams.graphicsMode = 1;
\t\t\tparams.forceFullscreen = true;
\t\t\tparams.showKeyboard = true;
\t\t\tparams.touchInput = true;
\t\t\tparams.vkType = 6;
\t\t\tif (!ProfilesManager.saveConfig(params)) throw new IllegalStateException("Can't save default Wasteland profile");
\t\t}"""
if old not in text:
    raise SystemExit("Could not patch MicroLoader default MIDlet profile")
text = text.replace(old, new, 1)
old = """\t\t\tif (params.showKeyboard) {
\t\t\t\tContextHolder.setVk(new VirtualKeyboard(params));
\t\t\t} else {"""
new = """\t\t\tif (params.showKeyboard) {
\t\t\t\tContextHolder.setVk(BuildConfig.FULL_EMULATOR
\t\t\t\t\t\t? new VirtualKeyboard(params) : new WastelandControls(params));
\t\t\t} else {"""
if old not in text:
    raise SystemExit("Could not patch MIDlet touch overlay selection")
text = text.replace(old, new, 1)
loader.write_text(text)
PY

cd "$J2ME_DIR"
# Keep the standalone port buildable on the currently published Android SDK 36.
sed -i "s/COMPILE_SDK = 37/COMPILE_SDK = 36/" build.gradle
sed -i "s/acra-dialog:5.14.2/acra-dialog:5.13.1/" app/build.gradle
chmod +x ./gradlew
./gradlew --no-daemon :app:assembleMidletDebug
