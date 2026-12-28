# Current handoff

Updated 2026-12-28 on Log.

## Active P0 Track (v2.6.152)

Converging all 3 live-reproduced P0 notification defects to 1:1 `marble` (Android 17) parity on OP12 (ColorOS 17) with zero adversarial-gesture artifacts, following `www/gpt-6.3-astra:high` architectural verdict (`astra_v152_review.md`):
1. **P0-1 (Lockscreen disappearing notifications + QS hard pop-in)**: `OplusNotificationContainerExImpl` overrides all 13 single-arg `Flow -> Flow` methods (10 return `FlowKt.emptyFlow()`, leaving `mMaxAlphaForKeyguard=0.0` on DOZING/OFF/OCCLUDED/PRIMARY_BOUNCER -> LOCKSCREEN wake; `mapNotificationKeyguardAlphaFlow` clamps with `_notificationAnimAlpha=0`). `v2.6.152` explicitly allowlists and passes through all 13 verified AOSP input flows when combined QS is enabled, selects one authoritative QS expansion source from `AospPanelsBridge` (no `maxOf()`), and triggers UI-thread `NSSLC.updateAlpha$2()` invalidation on bridge expansion changes.
2. **P0-2 (Group expand bright/milky flash + 1-frame dark drop + collapse ghost text)**: `v2.6.152` implements atomic geometry-ready Phase A/B surface handoff (preserving `summaryRow` surface until eligible child geometry is drawable, removing fallback/custom-card double writes), aborts only `ViewState.TAG_ANIMATOR_ALPHA` via `ViewState.abortAnimation` before/after `NCC.startAnimationToState` so OEM never starts a `0 -> 1` alpha animator on expanding children, and forces active-layout `selectLayout(false, true)` (respecting `isShowingPublic`) in `finalizeCollapsedGroupSurfacesNow`.
3. **P0-3 (Swipe dismissal truncating/squashing neighbor cards on `2->1` / half-rebound)**: `v2.6.152` scopes a narrow `DISMISS_REFLOW` gate on `ENR.setActualHeight` (`panels:cos17-enr-summary-clip-parity`) and `NCC.updateChildrenClipping` (preserving shelf clipping when `mClipBottomAmount > 0` and intentional multi-child collapse clipping), and makes `restoreClipAfterSwipe` ownership-aware so stale pre-swipe `clipBounds` rectangles are never replayed after reflow/ungroup.

## Verified repository and device state

- `v2.6.151` (`738116a`, `versionCode=490`) deployed on OP12 (`100.92.245.69:5555`); all 3 P0 bugs live-reproduced via `dumpsys` + screenrecord + Kimi frame audit and root-caused against OEM sources (`OplusNotificationContainerExImpl`, `NotificationChildrenContainer`, `ViewState`).
- `v2.6.152` (`versionCode=491`) drafted per `www/gpt-6.3-astra:high` verdict (`astra_v152_review.md`), compiling locally and pushing to `main` for CI Release APK.
- OP12 SystemUI `PID=30106` uptime > 75m (safe for single restart after installing `v2.6.152`; maintain >= 10m between `killall`s).

## Next tasks

1. Verify `:app:compileDebugKotlin`, push `v2.6.152` to `main`, download CI Release APK, install on OP12 (`100.92.245.69:5555`), and restart `com.android.systemui` once.
2. Re-run full P0 adversarial verification in both light & dark themes (sleep->wake `T1_base_ls`, lockscreen QS pull/cancel `T1A`, real Gmail group `G1_groups` + synthetic `VG1`, `S2_consecutive_2to1` & `S1_half_rebound`) with Kimi frame-by-frame audit.
3. Only after all P0 checks pass with zero regressions, proceed to P1 `TEST_MATRIX` module-by-module 30fps audit against `marble`.
