#!/bin/bash
# usage: build_apk.sh <project_dir> <keystore> <storepass> <out.apk>
set -e
P=$1; KS=$2; PASS=$3; OUT=$4
BT=${ANDROID_BT:-/home/claude/sdk/build-tools/34.0.0}; AJ=${ANDROID_JAR:-/home/claude/sdk/platforms/android-34/android.jar}
cd "$P"; rm -rf build/obj build/dex build/gen build/res.zip; mkdir -p build/obj build/dex
$BT/aapt2 compile --dir res -o build/res.zip
$BT/aapt2 link -o build/base.apk -I $AJ --manifest AndroidManifest.xml -A assets --java build/gen build/res.zip
javac --release 11 -nowarn -cp $AJ -d build/obj $(find src build/gen -name '*.java')
$BT/d8 --lib $AJ --min-api 24 --output build/dex $(find build/obj -name '*.class')
cd build; rm -f u.apk a.apk; cp base.apk u.apk; zip -qj u.apk dex/classes.dex; $BT/zipalign -f 4 u.apk a.apk
$BT/apksigner sign --ks "$KS" --ks-pass pass:$PASS --out "$OUT" a.apk
$BT/apksigner verify "$OUT" && echo "VERIFIED $OUT"
