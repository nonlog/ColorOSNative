#!/usr/bin/env bash
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
VERSION="v1.0.1"
VERSION_CODE="101"

ANDROID_SDK="${ANDROID_HOME:-${ANDROID_SDK_ROOT:-}}"
if [[ -z "$ANDROID_SDK" ]]; then
  echo "ANDROID_HOME or ANDROID_SDK_ROOT must be set" >&2
  exit 1
fi

BUILD_TOOLS_DIR="$(find "$ANDROID_SDK/build-tools" -mindepth 1 -maxdepth 1 -type d | sort -V | tail -n 1)"
PLATFORM_DIR="$(find "$ANDROID_SDK/platforms" -mindepth 1 -maxdepth 1 -type d | sort -V | tail -n 1)"

AAPT2="$BUILD_TOOLS_DIR/aapt2"
ZIPALIGN="$BUILD_TOOLS_DIR/zipalign"
APKSIGNER="$BUILD_TOOLS_DIR/apksigner"
ANDROID_JAR="$PLATFORM_DIR/android.jar"

for tool in "$AAPT2" "$ZIPALIGN" "$APKSIGNER" "$ANDROID_JAR"; do
  if [[ ! -f "$tool" ]]; then
    echo "Required Android SDK artifact not found: $tool" >&2
    exit 1
  fi
done

KS="${RRO_KEYSTORE_PATH:-$ROOT/build/rro-release.jks}"
KS_PASS="${RRO_KEYSTORE_PASS:-colorosnative}"
KEY_PASS="${RRO_KEY_PASS:-$KS_PASS}"
KEY_ALIAS="${RRO_KEY_ALIAS:-rro}"

mkdir -p "$(dirname "$KS")"
if [[ ! -f "$KS" ]]; then
  keytool -genkeypair \
    -keystore "$KS" \
    -storepass "$KS_PASS" \
    -keypass "$KEY_PASS" \
    -alias "$KEY_ALIAS" \
    -keyalg RSA \
    -keysize 2048 \
    -validity 10000 \
    -dname "CN=ColorOSNative,O=nonlog,C=SG" >/dev/null 2>&1
fi

DIST_DIR="$ROOT/dist"
STAGE="$DIST_DIR/module"
rm -rf "$DIST_DIR"
mkdir -p "$STAGE/system/product/overlay" "$STAGE/META-INF/com/google/android"

for ov in oplus settings wireless; do
  OV_DIR="$ROOT/overlays/$ov"
  TMP="$ROOT/build/$ov"
  rm -rf "$TMP"
  mkdir -p "$TMP"

  "$AAPT2" compile --dir "$OV_DIR/res" -o "$TMP/res.zip"
  "$AAPT2" link -I "$ANDROID_JAR" --manifest "$OV_DIR/AndroidManifest.xml" -o "$TMP/unsigned.apk" "$TMP/res.zip" --auto-add-overlay
  "$ZIPALIGN" -f 4 "$TMP/unsigned.apk" "$TMP/aligned.apk"

  OUT_APK="$STAGE/system/product/overlay/ColorOSNative_${ov}_RRO.apk"
  "$APKSIGNER" sign \
    --ks "$KS" \
    --ks-pass "pass:$KS_PASS" \
    --key-pass "pass:$KEY_PASS" \
    --ks-key-alias "$KEY_ALIAS" \
    --out "$OUT_APK" \
    "$TMP/aligned.apk"
  rm -f "${OUT_APK}.idsig"
  echo "BUILT: $OUT_APK ($(wc -c < "$OUT_APK") bytes)"
done

cat > "$STAGE/module.prop" <<EOF
id=coloros_native_rro
name=ColorOS Native RRO
version=$VERSION
versionCode=$VERSION_CODE
author=nonlog
description=Material You RRO companion module for ColorOSNative
EOF

cat > "$STAGE/META-INF/com/google/android/update-binary" <<EOF
#!/sbin/sh
umask 022
OUTFD=\$2
ui_print() { echo "ui_print \$1" > /proc/self/fd/\$OUTFD; echo "ui_print" > /proc/self/fd/\$OUTFD; }
ui_print "- Installing ColorOS Native RRO $VERSION..."
EOF

printf '#MAGISK\n' > "$STAGE/META-INF/com/google/android/updater-script"

ZIP_PATH="$DIST_DIR/ColorOSNative-RRO-$VERSION.zip"
(cd "$STAGE" && zip -qr "$ZIP_PATH" .)
echo "ZIP_READY: $ZIP_PATH ($(wc -c < "$ZIP_PATH") bytes)"
