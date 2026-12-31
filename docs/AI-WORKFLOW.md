# AI coding workflow

This project uses Pi as the primary coding environment. The user's configured `www` models and Pi's `pi-subagents` make it the practical place to coordinate work across providers. Codex is available for a separate review or a difficult issue when its Astra model is worth the cost.

## Model roles

- **GPT-6.2 Sol** owns the main session, technical decisions, difficult implementation, integration, and final acceptance. Use `high` for normal project work and raise reasoning only for a concrete hard problem.
- **DeepSeek V4.1 Flash** handles source exploration, call paths, isolated implementation tasks, and independent code review.
- **Kimi K3.2 Flash** handles bounded evidence work such as ADB collection, log filtering, CI tracking, and extracting relevant frames from recordings.
- **Muse Ember 1.1** handles bulk searches, summaries, and documentation maintenance.
- **Gemini Helium or Neon** is reserved for visual review when frame interpretation is difficult.
- **GPT-6.3 Astra** is a last-resort consultant for a persistent root-cause dispute, a high-risk cross-cutting change, or a problem Sol could not resolve after evidence-based attempts. Give it a short evidence packet and return implementation and verification to Pi.
- Do not assign work to GPT-6.1 Terra or GPT-6 Luna.

Model assignment is per task. Keep 2–4 independent tasks in flight, with explicit file ownership for edits. Use fresh, short-lived child contexts for bounded tasks. Only Sol integrates shared changes, and only one worker operates a given test device at a time.

## OnePlus 12 (OP12) device tests

The owner of this shared OP12 explicitly allows tests and screen recordings to interrupt their phone use. A lit screen or an active app is not a reason to pause, skip checks, or ask again. If the foreground changes, return to the test screen and verify the target before sending gestures.

- Coordinate with other ColorOSNative and Pixel AOD sessions. Check `D:/tmp/op12_wake_collab.md` and claim `D:/tmp/op12_device_lock.json` only when `owner=free`. Use `colorosnative` for ColorOSNative or `pixel_aod` for Pixel AOD. Only the holder may operate the phone. Wait for the other session to release it, then resume automatically.
- At the end of every device test session, even after a failed check, restore temporary settings and explicitly send `KEYCODE_SLEEP` to OP12. Verify `mWakefulness=Dozing` or `Asleep` with `dumpsys power` before releasing the lock. AOD may remain visible. **Screen-off tells the owner testing is finished.** Report any failure to confirm sleep, release your own lock, and notify the waiting session.

## Engineering boundaries

- Use repository source and current runtime evidence as truth. Treat old session conclusions as leads until verified.
- Perform Android framework and OEM APK decompilation on marble. Do not run JADX on Log.
- Build release APKs through `.github/workflows/ci.yml` on GitHub Actions. Do not run heavy Gradle builds locally.
- Validate device behavior on the named phone with logs, recordings, or screenshots. A passing build alone does not prove a UI fix.
- Keep large recordings and full logs on disk. Send workers only the relevant files or cropped frames, and return concise findings with paths, frame ranges, and evidence.
- Preserve working tree changes from other work. Review status and diffs before modifying files.

## Normal task flow

1. Sol reads this workflow, `AI-HANDOFF.md`, relevant project memory, and current source/state.
2. Sol writes a small investigation split. Delegate source archaeology to DeepSeek, runtime evidence to Kimi, and bulk/document work to Muse. Give each worker one question, a bounded context, and an expected report format.
3. Sol compares findings against live code and evidence, identifies the root cause, and owns high-risk or cross-cutting changes. A Flash worker may implement only a small, isolated change with named file ownership.
4. DeepSeek reviews the diff independently. Sol resolves review findings and checks affected callers and regressions.
5. Kimi tracks GitHub Actions and performs device verification. The report must state exactly which device, build, actions, logs, and visual evidence were checked.
6. Sol records verified outcomes and remaining work in `AI-HANDOFF.md`. Escalate to Astra only when a specific decision still needs a stronger independent analysis.

## Current handoff

See [`AI-HANDOFF.md`](AI-HANDOFF.md) for the active notification-shade issue, known state, evidence paths, and the next bounded tasks.

## Pi startup

Start the project lead with:

```powershell
pi --model www/gpt-6.2-sol --thinking high
```

Use the installed `pi-subagents` extension with explicit `www/<model-id>` overrides for each child. Never let a child silently inherit Astra for routine work. If a model ID is rejected, check the live Pi model catalog and report the mismatch rather than substituting Terra or Luna.
