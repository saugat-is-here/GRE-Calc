# Testing

Run build.ps1 and check for `19 passed` and `Verifies`. The Java checks cover precedence, grouped expressions, decimals, signs, roots, memory, clear entry, overflow, underflow and error recovery.

## Manual Android checks

- Launch in portrait. Confirm that the five keypad rows, Transfer Display and SP credit fit on screen.
- Enter 2 + 9 √ = and expect 5. Enter 2 + 9 = √ and expect 3.3166248.
- Press C, 7, M+, C, 3, M+, MR. Expect 10 and M. MC removes the indicator.
- Enter 6 ÷ 0 = and expect ERROR. Press C to recover.
- Copy 1,234 with Transfer Display and paste into a text field. Expect 1234.

These device checks are separate from the automated tests.
