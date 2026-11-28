# Wasteland Mobile

A clean Android-first adaptation of **Wasteland: Phase One**. This project is isolated on the `wasteland-android` branch and intentionally contains no Art of War or Wreckline gameplay.

## Project rules
- Wasteland-only gameplay: metal, energy, chemicals; metallurgical, power and chemical plants; robot assembly from chassis, weapon and electronics; capture and squad orders.
- Android-first landscape interface: tap/drag selection, tap-to-order, contextual capture, pinch zoom and one-handed command tray.
- Original JAR is retained only as a local reference archive in `reference/wasteland-original.jar`; the Android runtime is a native implementation, not a MIDP emulator.
- Original assets must be extracted and audited from that archive before being integrated. Do not substitute Art of War assets.

## Build
Open this project in Android Studio or run `gradle assembleDebug` with Android SDK 35 installed.
