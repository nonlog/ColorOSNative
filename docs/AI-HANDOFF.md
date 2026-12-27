# Current handoff

Updated 2026-12-28 on Log.

## Active P0 Track (v2.6.151)

Converging all 4 P0 notification defects to 1:1 `marble` (Android 17) parity on OP12 (ColorOS 17) with zero adversarial-gesture artifacts:
1. **P0-1 (Lockscreen slow/fast QS pull fade)**: `v2.6.150` eliminated the `qsExpansion=0.044` hard cut, but AOSP `alphaForShadeAndQsExpansion$2$1` only emits binary `1.0f` during lockscreen QS pull. `v2.6.151` clamps `mMaxAlphaForKeyguard` to `(1 - qs)^2` before `NSSLC.updateAlpha$2()` (restored in `finally`) and triggers `updateAlpha$2()` from `NSSLC.setQsExpansionFraction`, letting OEM perform the single `setAlpha` + `syncVisibilityForKeyguardQsCoverAlpha` write.
2. **P0-2 (Group expand/collapse ghost text & `exp_top` text collision)**: `v2.6.150` eliminated the 825px frosted blur sheet and random child highlight flash, but removing `updateChildrenClipping()` left ColorOS 17 tap-expand/collapse children unclipped (since OEM `NCC.setActualHeight` is gated behind `mIsUserSwipingToExpandRow`). `v2.6.151` restores single-entry `ENR.setActualHeight(int, boolean)` clipping parity (non-HUN summaries) and enforces a `20dp` minimum collapsed single-line pitch.
3. **P0-3 (Swiped card overlapping rising neighbor / edge remnants)**: Decompiled OEM `SwipeHelper.java:576` skips swipe fade when `getHasOplusLogic()==true`, and `ENR.setContentAlpha` only fades content (not background). `v2.6.151` adds a single-owner whole-row `swipeFadeFactor` driven by `SwipeHelper.updateSwipeProgressFromOffset` + `syncRowSwipeState` (composed in `updateState`, reset on rebound/reuse).
4. **P0-4 (2->1 persistent 200-300px empty hole & S2 consecutive swipe 330px gap/snap)**: OEM `NCC.getIntrinsicHeight()` counts confirmed-dismissed children while still in `mAttachedChildren`, and `removeNotification` previously gated height reflow to `>= 2` children. `v2.6.151` excludes confirmed dismissed/removed children in `NCC.getIntrinsicHeight()` (returning lone survivor height for 2->1 and `0` when all dismissed) and triggers reflow on `ENR.performDismiss` and `removeNotification` (`>= 1`).

## Verified repository and device state

- `v2.6.150` (`8b8be8a`, `versionCode=489`) verified on OP12 (`100.92.245.69:5555`): S3 PASS, 825px blur sheet GONE, random highlight flash GONE; residual P0-1/2/3/4 audited via OEM decompilation + `www/gpt-6.3-astra:high` (`astra_v151_verdict.txt`).
- `v2.6.151` (`versionCode=490`) compiled locally (`:app:compileDebugKotlin` BUILD SUCCESSFUL) and pushed to `main` for GitHub Actions release build.
- OP12 SystemUI `PID=8140` uptime > 75m (safe for single restart after installing `v2.6.151`; maintain >= 10m between `killall`s).

## Next tasks

1. Wait for GitHub Actions release APK for `v2.6.151`, download and install on OP12 (`100.92.245.69:5555`), restart `com.android.systemui` once.
2. Run full P0 adversarial 120fps / 30fps frame-by-frame verification (lockscreen slow/fast pull + mid-pull cancel, `exp_vg` + `exp_top` expand/collapse, S1 half-swipes/rebounds, S2 fast consecutive swipes, S3/sw_2to1 2->1 ungroup, S4 standalone adjacent swipe, light/dark switch) and inspect via Kimi.
3. Only after all P0 checks pass cleanly, proceed to P1 `TEST_MATRIX` module-by-module 30fps audit against `marble`.
