Set-Location $PSScriptRoot
New-Item -ItemType Directory -Force build | Out-Null
Push-Location build
try {
$ErrorActionPreference="Stop"
$sdk=Join-Path $env:USERPROFILE 'AppData\Local\Android\Sdk'
$b="$sdk\build-tools\36.0.0"
$a="$sdk\platforms\android-35\android.jar"
function CheckBuild {if($LASTEXITCODE){throw "Build failed"}}
New-Item -Force -ItemType Directory -Path classes,dex,generated,tests | Out-Null
& "$b\aapt2.exe" compile --dir ..\res -o res.zip
CheckBuild
& "$b\aapt2.exe" link -I $a --manifest ..\AndroidManifest.xml --java generated -o base.apk res.zip
CheckBuild
javac --release 8 -encoding UTF-8 -cp $a -d classes ..\src\Calc.java ..\src\Main.java generated\np\saugat\grecalc\R.java
CheckBuild
javac -encoding UTF-8 -cp classes -d tests ..\Test.java
CheckBuild
java -cp "classes;tests" np.saugat.grecalc.Test
CheckBuild
jar cf code.jar -C classes .
& "$b\d8.bat" --lib $a --min-api 23 --output dex code.jar
CheckBuild
jar uf base.apk -C dex classes.dex
CheckBuild
& "$b\zipalign.exe" -f 4 base.apk aligned.apk
CheckBuild
if(!(Test-Path key.p12)){
$env:GREPASS=[guid]::NewGuid().ToString()
[IO.File]::WriteAllText("$pwd\pass",$env:GREPASS)
keytool -genkeypair -alias calc -keystore key.p12 -storepass:env GREPASS -keyalg RSA -keysize 2048 -validity 10000 -dname "CN=GRE Practice"
CheckBuild
}
$env:GREPASS=Get-Content pass
& "$b\apksigner.bat" sign --ks key.p12 --ks-pass env:GREPASS --out GRE-Calc-1.1.apk aligned.apk
CheckBuild
& "$b\apksigner.bat" verify --verbose GRE-Calc-1.1.apk
CheckBuild
& "$b\aapt.exe" dump badging GRE-Calc-1.1.apk | Select-String "package:|sdkVersion|launchable"

} finally { Pop-Location }
