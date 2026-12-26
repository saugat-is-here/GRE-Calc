# Publish GRE Calc

1. Extract the source ZIP. Create an empty repository named **GRE-Calc** on GitHub. Leave the automatic README and license options unchecked.
2. Open a terminal in the extracted folder containing README.md and .gitignore.
3. Run the commands below, replacing YOUR-USERNAME with your account name. Check the staged files before committing. Exclude signing keys, passwords and build output.

```sh
git init -b main
git add .
git status --short
git commit -m "Add GRE Calc 1.1 with SP branding and calculation tests"
git remote add origin https://github.com/YOUR-USERNAME/GRE-Calc.git
git push -u origin main
```

4. To distribute the installer separately, create a GitHub release tagged v1.1 and attach the signed APK. Keep the same signing key for future updates.

Suggested description — Offline GRE practice calculator for Android with eight-digit display, memory and clipboard transfer.
