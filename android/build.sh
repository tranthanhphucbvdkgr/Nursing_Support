#!/bin/sh
# Đóng gói APK từ thư mục gốc của repo (index.html, fonts, icons).
# Ubuntu/Debian: sudo apt install aapt apksigner android-sdk-platform-23 dalvik-exchange zipalign default-jdk
# Dùng: KEYSTORE=/đường/dẫn/release.keystore KS_PASS=matkhau ./android/build.sh
set -e
cd "$(dirname "$0")"
: "${KEYSTORE:?Đặt biến KEYSTORE trỏ tới file khóa ký (không để khóa trong repo)}"
: "${KS_PASS:?Đặt biến KS_PASS là mật khẩu khóa}"
KS_ALIAS="${KS_ALIAS:-hotrodd}"
AJ=/usr/lib/android-sdk/platforms/android-23/android.jar
BT=/usr/lib/android-sdk/build-tools/debian
rm -rf build && mkdir -p build/gen build/obj build/assets/www
cp ../index.html ../fonts.css ../manifest.webmanifest build/assets/www/
cp -r ../fonts ../icons build/assets/www/
aapt package -f -m -J build/gen -M AndroidManifest.xml -S res -I $AJ
javac -nowarn --release 8 -classpath $AJ -d build/obj build/gen/vn/ttytgiongrieng/hotrodieuduong/R.java src/vn/ttytgiongrieng/hotrodieuduong/*.java
$BT/dx --dex --min-sdk-version=21 --output=build/classes.dex build/obj
aapt package -f -M AndroidManifest.xml -S res -A build/assets -I $AJ -F build/unsigned.apk -0 woff2 -0 png
(cd build && aapt add unsigned.apk classes.dex >/dev/null)
zipalign -f -p 4 build/unsigned.apk build/aligned.apk
apksigner sign --ks "$KEYSTORE" --ks-pass "pass:$KS_PASS" --key-pass "pass:$KS_PASS" --ks-key-alias "$KS_ALIAS" --min-sdk-version 21 --out HoTroDieuDuong.apk build/aligned.apk
rm -rf build HoTroDieuDuong.apk.idsig
echo "Xong: $(pwd)/HoTroDieuDuong.apk"
