<p align="center">
  <img src=".github/assets/logo.svg" alt="Calculator with dollar signs for eyes" height="150">
</p>

<h1 align="center">Neo calculator</h1>

<p align="center">An example app for learning how to write patches. It is annoying on purpose.</p>

## What is this?

Neo calculator exists for one reason: the example patches of the
[Morphe patches template](https://github.com/MorpheApp/morphe-patches-template) need an app to patch.

Learning to write patches with a real app is hard. Real apps are huge, change all the time, and belong to someone else.
Neo calculator is a small app with the same kind of code you find in real apps, and with the source code next to it.
You can look at the source, look at what it becomes in the release build, and see how each example patch changes it.

It is **not** meant to be your calculator. It is not in any app store, and new features are only added
if an example patch needs them.

## What is wrong with it?

Everything that people write patches for, and a few things that nobody has dared to ship yet:

- Banners, fullscreen ads, ads in your history, and a sale that never ends
- Analytics, and 1,482 partners you can reject one at a time
- A `%` key that is installed, but locked
- Popups that ask for a rating, your location, your streak and your prediction of the result
- An 8 key that was slowed down to protect your battery
- An AI that is always wrong
- Fees for converting money, and a fee for adding the fee
- The number 7, which is not available in your country
- Prices that go up while you look at them, and that you cannot take a screenshot of
- A trial version, which is on day 4,096 of 30
- A display that gets tired of calculating, until it fades and hangs crooked
- A button to clear your history, which has been rolling out to 0% of users since the first release

## Is any of it real?

No, with one exception: some popups have an **Is this real?** button, which shows a fact about the real case that
inspired the joke. Everything else is made up:

- All ads are jokes that are part of the app. Tapping one opens [example.com](https://example.com).
- The shop is fake. There is no way to pay, and nothing is ever charged.
- Analytics are only written to the log of your device. Nothing is collected or sent.
- The location, contacts and microphone permissions are asked for and then never used.
- The app only connects to GitHub, to check for a new release and to get exchange rates.

## Try the example patches

1. Download the APK from the [latest release](https://github.com/MorpheApp/neo-calculator/releases/latest).
2. Install it and use it for a few minutes, so you know what you are about to fix.
3. Build the patches of the [patches template](https://github.com/MorpheApp/morphe-patches-template)
   and patch the APK with [Morphe Desktop](https://github.com/MorpheApp/morphe-desktop).

The README of the template lists all example patches and what each of them teaches.

Every popup can be opened from **Settings > Annoyance menu**, so you do not have to wait for one to test a patch.

## Look inside

Release builds are optimized and obfuscated with R8, the same as most real apps. To see what a patch has to work with,
open the APK in a decompiler such as [jadx](https://github.com/skylot/jadx), and compare it with the source code here.

Not everything is obfuscated the same, because it never is in real apps either:

| Code | In the release build | How a patch can find it |
|---|---|---|
| Most classes | Renamed and moved to another package | By what the code does, such as its strings, calls and resources |
| `analytics` | Class is renamed, but the package is not | By the package |
| `plus.NeoPlus` | Class keeps its name, its methods are renamed | By the class |
| `calculator.Evaluator` | Class and `evaluate()` keep their name | By the class and method |
| Activities and custom views | Class keeps its name, because Android needs it | By the class |
| `edition.Edition` | Has three methods that are identical | By the code that calls the method |
| `fatigue.Fatigue` | Has three methods that are identical, and one method calls all of them | By what the returned value is used for |
| `history.HistoryEntry` | Has two fields of the same type, and no other code | By the code that uses the field |
| Feature flags | Only a number is left, the name is gone | By the number |
| `neoads` | Public classes and methods keep their name, like in most ad libraries | By the class and method |

The obfuscated names are different in each release. A patch must never use them.

## Building

```bash
./gradlew assembleRelease
```

The APK is in `app/build/outputs/apk/release`. Without the release key it is signed with your debug key, and the app
will notice and complain about it. That is also something to patch.

## Changing the app

- The example patches depend on this code. After a change, build the app and check that all patches still work.
- R8 merges small methods into the code that calls them. Add `@PatchTarget` to a method that a patch has to find.
  The method then stays separate, but is still renamed. Some of these methods have no example patch. They are for the
  practice tasks in the README of the template.
- Names that are kept on purpose are in [proguard-rules.pro](app/proguard-rules.pro), with the reason for each.
- Make changes on the `dev` branch and use [semantic commits](https://www.conventionalcommits.org).
  The version number and the changelog are updated when a release is made.

## License

Neo calculator is licensed under the [GNU General Public License v3.0](LICENSE).
The Saira font is licensed under the [SIL Open Font License](licenses/Saira-OFL.txt).
