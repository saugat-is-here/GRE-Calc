<p align="center"><img src="docs/SP.svg" width="112" alt="SP"></p>

# GRE Calc

**An offline Android practice calculator by Saugat Poudel.** Version 1.1 runs on Android 6.0 and newer. It uses native Java views and requests no Android permissions.

## Try it

Enter `1 + 2 × 4 =` to get **9**. Then enter `( 1 + 2 ) × 4 =` to get **12**. The calculator applies multiplication before addition unless parentheses change the order.

| Key | Action |
| --- | --- |
| M+, MR, MC | Add the displayed value to memory, recall the total, or clear memory |
| C, CE | Clear the calculation or just the current entry |
| ±, √ | Change the sign or take the square root of the displayed value |
| Transfer Display | Copy the number without grouping commas to the Android clipboard |

The display shows up to eight digits. Press C after an error. For example, dividing by zero displays ERROR.

## Install or build

Open the signed APK on your Android phone and tap **Install**. To build from source, follow [BUILD.md](BUILD.md). See [TESTING.md](TESTING.md) for checks and [CHANGELOG.md](CHANGELOG.md) for releases.

## Repository guide

- [Main.java](src/Main.java) builds the keypad, handles taps and copies results.
- [Calc.java](src/Calc.java) evaluates operations and maintains memory.
- [Test.java](Test.java) runs the arithmetic checks without Android.
- [Signature layout](res/layout/sp_signature.xml) displays the SP logo and author credit.

Independent practice app inspired by the [ETS calculator guide](https://www.ets.org/pdfs/gre/on-screen-calculator-guidelines.pdf). It is not affiliated with or endorsed by ETS. GRE is a trademark of ETS.

[Privacy](PRIVACY.md) · [Copyright](COPYRIGHT.md) · [Publishing on GitHub](GITHUB.md)

© 2026 Saugat Poudel. All rights reserved.
