#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_DIR="$(cd "$SCRIPT_DIR/.." && pwd)"
BUILD_DIR="${BUILD_DIR:-$HOME/.cache/busya-flashlight-build}"
OUT_APK="${OUT_APK:-$PROJECT_DIR/BusyaFlashlight.apk}"
KEYSTORE="${KEYSTORE:-$BUILD_DIR/busya-flashlight.keystore}"
ANDROID_JAR="${ANDROID_JAR:-$HOME/.cache/busya-timer-build/android-34.jar}"
ANDROID_JAR_URL="https://raw.githubusercontent.com/Sable/android-platforms/master/android-34/android.jar"

if ! command -v javac >/dev/null 2>&1; then
    JAVAC_FOUND="$(find "${PREFIX:-/usr}/lib/jvm" -maxdepth 3 -name javac -type f 2>/dev/null | head -n 1 || true)"
    if [ -n "$JAVAC_FOUND" ]; then
        PATH="$(dirname "$JAVAC_FOUND"):$PATH"
    fi
fi

mkdir -p "$BUILD_DIR/res_compiled" "$BUILD_DIR/gen" "$BUILD_DIR/classes" "$BUILD_DIR/dex" "$BUILD_DIR/apk_root"

if [ ! -f "$ANDROID_JAR" ]; then
    echo "[0/5] Downloading android-34.jar..."
    mkdir -p "$(dirname "$ANDROID_JAR")"
    curl -sSL "$ANDROID_JAR_URL" -o "$ANDROID_JAR"
fi

echo "[1/5] Compiling & linking Android resources with aapt2..."
rm -rf "$BUILD_DIR/res_compiled"/* "$BUILD_DIR/gen"/* "$BUILD_DIR/classes"/* "$BUILD_DIR/dex"/* \
       "$BUILD_DIR/unaligned.apk" "$BUILD_DIR/aligned.apk"

aapt2 compile --dir "$PROJECT_DIR/android/app/src/main/res" -o "$BUILD_DIR/res_compiled"
aapt2 link \
    -I "$ANDROID_JAR" \
    --manifest "$PROJECT_DIR/android/app/src/main/AndroidManifest.xml" \
    --java "$BUILD_DIR/gen" \
    -o "$BUILD_DIR/unaligned.apk" \
    "$BUILD_DIR/res_compiled"/*.flat

echo "[2/5] Compiling Java sources..."
javac \
    --release 8 \
    -cp "$ANDROID_JAR" \
    -d "$BUILD_DIR/classes" \
    "$BUILD_DIR/gen/org/busya/flashlight/R.java" \
    "$PROJECT_DIR/android/app/src/main/java/org/busya/flashlight/"*.java

echo "[3/5] Converting bytecode to DEX with d8..."
CLASS_FILES="$(find "$BUILD_DIR/classes" -name '*.class' -type f)"
d8 \
    --lib "$ANDROID_JAR" \
    --min-api 24 \
    --output "$BUILD_DIR/dex" \
    $CLASS_FILES

cp "$BUILD_DIR/dex/classes.dex" "$BUILD_DIR/apk_root/classes.dex"

echo "[4/5] Packaging classes.dex into APK..."
(
    cd "$BUILD_DIR/apk_root"
    zip -r -u "$BUILD_DIR/unaligned.apk" classes.dex
)

echo "[5/5] Aligning & signing APK..."
zipalign -f -p 4 "$BUILD_DIR/unaligned.apk" "$BUILD_DIR/aligned.apk"

if [ ! -f "$KEYSTORE" ]; then
    keytool -genkeypair \
        -v \
        -keystore "$KEYSTORE" \
        -storepass busyaflashlight \
        -alias busyaflashlight \
        -keypass busyaflashlight \
        -keyalg RSA \
        -keysize 2048 \
        -validity 10000 \
        -dname "CN=BusyaTM Flashlight,O=BusyaTM,C=RU"
fi

apksigner sign \
    --ks "$KEYSTORE" \
    --ks-pass pass:busyaflashlight \
    --key-pass pass:busyaflashlight \
    --ks-key-alias busyaflashlight \
    --out "$OUT_APK" \
    "$BUILD_DIR/aligned.apk"

apksigner verify "$OUT_APK"
ls -lh "$OUT_APK"
echo "Done! APK saved to: $OUT_APK"
