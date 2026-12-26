# Build on Windows

Install a JDK with java, javac, jar and keytool on PATH. Set JAVA_HOME to that JDK. The build was tested with JDK 25. In Android Studio's SDK Manager install Android SDK Platform 35 and Android SDK Build-Tools 36.0.0. The script expects the SDK under your Windows profile in AppData/Local/Android/Sdk. Adjust $sdk in build.ps1 for other locations.

Open PowerShell in the project root and run

```powershell
.\build.ps1
```

The script uses the SDK command-line tools directly. It compiles resources and Java, runs the tests, creates DEX bytecode, aligns the APK and verifies its signature. The result is **build/GRE-Calc-1.1.apk**.

The first run creates a private signing key and plaintext password under build/. Keep both private and back them up securely before cleaning this folder. Never publish them. A local rebuild uses its own signing key and cannot update the supplied signed APK in place. Use a separate test device or uninstall the supplied app before testing a differently signed build.
