$ErrorActionPreference = "Stop"

$root = $PSScriptRoot
$version = "v1.0.1"
$versionCode = "101"

$androidSdk = if ($env:ANDROID_HOME) { $env:ANDROID_HOME } elseif ($env:ANDROID_SDK_ROOT) { $env:ANDROID_SDK_ROOT } else { "D:\Android\sdk" }
$buildToolsRoot = Join-Path $androidSdk "build-tools"
$buildToolsDir = Get-ChildItem -Directory $buildToolsRoot -ErrorAction Stop | Sort-Object Name -Descending | Select-Object -First 1 -ExpandProperty FullName
$platformsRoot = Join-Path $androidSdk "platforms"
$platformDir = Get-ChildItem -Directory $platformsRoot -ErrorAction Stop | Sort-Object Name -Descending | Select-Object -First 1 -ExpandProperty FullName

$aapt2 = Join-Path $buildToolsDir "aapt2.exe"
$zipalign = Join-Path $buildToolsDir "zipalign.exe"
$apksigner = Join-Path $buildToolsDir "apksigner.bat"
$androidJar = Join-Path $platformDir "android.jar"

foreach ($tool in @($aapt2, $zipalign, $apksigner, $androidJar)) {
    if (-not (Test-Path $tool)) {
        throw "Required Android SDK artifact not found: $tool"
    }
}

$ks = if ($env:RRO_KEYSTORE_PATH) { $env:RRO_KEYSTORE_PATH } else { Join-Path $root "rro-release.jks" }
$ksPass = if ($env:RRO_KEYSTORE_PASS) { $env:RRO_KEYSTORE_PASS } else { "colorosnative" }
$keyPass = if ($env:RRO_KEY_PASS) { $env:RRO_KEY_PASS } else { $ksPass }
$keyAlias = if ($env:RRO_KEY_ALIAS) { $env:RRO_KEY_ALIAS } else { "rro" }

if (-not (Test-Path $ks)) {
    & keytool -genkeypair `
        -keystore $ks `
        -storepass $ksPass `
        -keypass $keyPass `
        -alias $keyAlias `
        -keyalg RSA `
        -keysize 2048 `
        -validity 10000 `
        -dname "CN=ColorOSNative,O=nonlog,C=SG" 2>&1 | Out-Null
}

$distDir = Join-Path $root "dist"
$stage = Join-Path $distDir "module"
Remove-Item -Recurse -Force $distDir -ErrorAction SilentlyContinue
New-Item -ItemType Directory -Force (Join-Path $stage "system\product\overlay"), (Join-Path $stage "META-INF\com\google\android") | Out-Null

foreach ($ov in @("oplus", "settings", "wireless")) {
    $ovDir = Join-Path $root "overlays\$ov"
    $tmp = Join-Path $root "build\$ov"
    Remove-Item -Recurse -Force $tmp -ErrorAction SilentlyContinue
    New-Item -ItemType Directory -Force $tmp | Out-Null

    & $aapt2 compile --dir (Join-Path $ovDir "res") -o (Join-Path $tmp "res.zip")
    & $aapt2 link -I $androidJar --manifest (Join-Path $ovDir "AndroidManifest.xml") -o (Join-Path $tmp "unsigned.apk") (Join-Path $tmp "res.zip") --auto-add-overlay
    & $zipalign -f 4 (Join-Path $tmp "unsigned.apk") (Join-Path $tmp "aligned.apk")

    $outApk = Join-Path $stage "system\product\overlay\ColorOSNative_${ov}_RRO.apk"
    & $apksigner sign --ks $ks --ks-pass "pass:$ksPass" --key-pass "pass:$keyPass" --ks-key-alias $keyAlias --out $outApk (Join-Path $tmp "aligned.apk")
    Remove-Item -Force "${outApk}.idsig" -ErrorAction SilentlyContinue
    Write-Output "BUILT: $outApk ($((Get-Item $outApk).Length) bytes)"
}

$moduleProp = @(
    "id=coloros_native_rro"
    "name=ColorOS Native RRO"
    "version=$version"
    "versionCode=$versionCode"
    "author=nonlog"
    "description=Material You RRO companion module for ColorOSNative"
) -join "`n"
[System.IO.File]::WriteAllText((Join-Path $stage "module.prop"), $moduleProp, (New-Object System.Text.UTF8Encoding($false)))

$updateBinary = @(
    "#!/sbin/sh"
    "umask 022"
    "OUTFD=`$2"
    "ui_print() { echo `"ui_print `$1`" > /proc/self/fd/`$OUTFD; echo `"ui_print`" > /proc/self/fd/`$OUTFD; }"
    "ui_print `"- Installing ColorOS Native RRO $version...`""
    ""
) -join "`n"
[System.IO.File]::WriteAllText((Join-Path $stage "META-INF\com\google\android\update-binary"), $updateBinary, (New-Object System.Text.UTF8Encoding($false)))
[System.IO.File]::WriteAllText((Join-Path $stage "META-INF\com\google\android\updater-script"), "#MAGISK`n", (New-Object System.Text.UTF8Encoding($false)))

$zipPath = Join-Path $distDir "ColorOSNative-RRO-$version.zip"
Compress-Archive -Path (Join-Path $stage "*") -DestinationPath $zipPath -Force
Write-Output "ZIP_READY: $zipPath ($((Get-Item $zipPath).Length) bytes)"
