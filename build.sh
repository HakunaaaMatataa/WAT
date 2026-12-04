#!/bin/bash
# Builds WAT.apk. apksigner asks for the key password.
set -e
cd "$(dirname "$0")"
: "${KEYSTORE:?Set KEYSTORE to your signing key file}"
J=${ANDROID_JAR:-/usr/lib/android-sdk/platforms/android-23/android.jar}
O=build-out; rm -rf $O; mkdir -p $O/obj
javac --release 8 -classpath "$J" -d $O/obj app/src/com/hakunamatata/iksgames/MainActivity.java
dalvik-exchange --dex --output=$O/classes.dex $O/obj
aapt package -f -M app/AndroidManifest.xml -S app/res -A app/assets -I "$J" -F $O/unsigned.apk
(cd $O && zip -q unsigned.apk classes.dex)
zipalign -f -p 4 $O/unsigned.apk $O/aligned.apk
apksigner sign --ks "$KEYSTORE" --out $O/WAT.apk $O/aligned.apk
echo "Built $O/WAT.apk"
