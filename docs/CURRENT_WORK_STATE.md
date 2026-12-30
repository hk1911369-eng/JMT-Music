# JMT Music — Current Work State

Last refreshed: 31 December 2026 (Asia/Dhaka)
Canonical repository: https://github.com/hk1911369-eng/JMT-Music
Former repository name: hk1911369-eng/BitChord
Upstream: kushagrasinghx/BitChord
Default branch: main
Main SHA: 7fea3d11b6e76d142ff78ce36fd24034c820cac0

## Current active task

Task: JMT-MUSIC-SMART-MIX-PREVIEW-FRESHNESS-001
PR: #12 — https://github.com/hk1911369-eng/JMT-Music/pull/12
Branch: fix/smart-mix-stale-preview
Current head before this handoff refresh: 0ec804b8fda1e571c675be4cb06ed6dc1fb93152
Base: feat/local-smart-mix-ui-queue at 01034791372d4df2d4defd72cb723b3deaa0be54 (PR #7)
Source/test candidate: 5bb92840b1ef99c2af203858cb3d23f5215f283a
Status: open, draft, unmerged.

The implementation binds each generated preview to its candidate snapshot and source revision. Preview and queue actions are exposed only while both remain current. Composer-control edits alone do not invalidate a preview. The focused regression test covers unchanged candidates, changed local history and changed source revision.

### Verification evidence

The source/test candidate 5bb92840b1ef99c2af203858cb3d23f5215f283a has successful automated evidence:
- EIRS run 51529272491, job 159251446687 — passed.
- Check run 51529272494 — Android job 159251539210 passed unit tests and dev APK build; Go job 159251539699 passed build, vet and tests.
- TV run 51529272479, job 159251550453 — passed.
- Android dev artifact 17746445502, 373,215,134 bytes, SHA-256 3d951d61545d75e279a8a978a0a5e9176b1acb6326f0dd589fde93a68461524c.
- Android TV dev artifact 17745161885, 101,287,639 bytes, SHA-256 07edb1bf4d1eaa174df2bec84daf9aca5706794bff05484c8f0d302e4f69ddf6.

The later handoff-only head 0ec804b8fda1e571c675be4cb06ed6dc1fb93152 has exact-head workflows:
- EIRS run 52821084158, job 163506737505.
- Check run 52821084181, Android job 163506737175 and Go job 163506736296.
- TV run 52821084331, job 163506737546.
At last poll all remained queued/pending with no steps started. These are not pass/fail evidence. A subsequent handoff commit will have a new SHA and requires its own exact-head workflow evidence.

### Outstanding acceptance criteria

No physical-device or listening validation has been performed. Still required: permission transitions, local source refresh invalidation, preview editing/regeneration, Add to Queue, Play Next, Play Mix, undo after intervening queue edits, process recreation, accessibility and actual listening behavior. Do not substitute CI for device evidence. No reproduced source defect is currently recorded after the verified source/test candidate.

## EIRS repository identity repair

PR #11 — https://github.com/hk1911369-eng/JMT-Music/pull/11
Branch: fix/eirs-canonical-identity-base
Head: 9e6c754e6db42873645378e8cfce8506146b0651
Base: feat/jmt-music-eirs-continuity at ba15b2a0dddf0388d52ec65bf37c0d0034dfe057
Status: open, draft, unmerged.

The active capsule uses hk1911369-eng/JMT-Music. Evidence records retain the repository where their historical event occurred. Live verification builds API URLs from each evidence record's repository and accepts only the explicit BitChord-to-JMT-Music rename redirect. Regression tests cover active identity, historical evidence, URL/repository mismatch, record-specific API URL construction, the expected rename redirect and unrelated repository rejection. Historical evidence ledger records were not rewritten.

Exact-head evidence for 9e6c754e6db42873645378e8cfce8506146b0651:
- EIRS run 51527019073, job 159244118441 — passed.
- Check run 51527019140 — Android job 159244146887 passed unit tests and dev APK build; Go job 159244147649 passed build, vet and tests.
- No submitted reviews or inline review comments were returned for PR #11 at latest inspection.

## PR stack and repository state

Open draft PRs at latest inspection:
- #1 rebrand/Liquid Glass, independent of the Smart Mix stack; head 56789669ba5454e12fa0016372713a529c2c4cdb.
- #2 EIRS foundation; head ba15b2a0dddf0388d52ec65bf37c0d0034dfe057.
- #3 local-first Smart Mix engine; head 63b2638cb73a277407c62304a57c8fa7f8b58894; based on PR #5.
- #5 Gradle CI timeouts; head bcf27b2ada147b3f6a53fd19cc467ca476f3015f; intended base PR #11.
- #6 product expectations; head f109cf31a7f9753144076d9999aed731a3b9f6d4; intended base PR #11.
- #7 Smart Mix UI/queue; head 01034791372d4df2d4defd72cb723b3deaa0be54; based on PR #3.
- #8 Analog Heritage design system; head 81b8af56a45de71f8dc7432d5d19bd0dade58db8; based on PR #6.
- #9 Analog Heritage Now Playing first visual prototype; head 5fb44b080f85a0710fc8b3a8e3f03da3f3cfe815; based on PR #8.
- #10 parallel EIRS identity repair; head 22203d97c63f2100460d28da8ba4598d47bde1d2; based on PR #9.
- #11 EIRS identity repair described above.
- #12 Smart Mix preview freshness described above.
PR #4 is merged. No PR #11 or #12 reviews or inline review comments were returned. No merge, signing, publishing, release, deployment or distribution was performed or authorized.

### Known branch-stack discrepancy

PR #5 and PR #6 still report base branch fix/eirs-canonical-identity-base at SHA d5613a8c0aca22aa678f49918f6f86d32c70d19f, while that branch currently points to 9e6c754e6db42873645378e8cfce8506146b0651. GitHub compare showed the current branch three commits ahead and zero behind the older SHA. Do not retarget, rewrite or otherwise alter the stacked branches until this discrepancy is investigated with fresh compare/PR evidence.

## Product and engineering boundaries

- Product direction: JMT Music — “Analog Soul. Digital Freedom.”; “Analog Heritage × Modern Hi-Fi”.
- Preserve inherited playback, local/offline library, online sources, downloads, lyrics, audio routing, integrations, TV/Wear OS, accessibility and GPL-3.0/upstream attribution.
- Preserve production application ID com.music.bitchord and development application ID com.dev.bitchord.
- No paid APIs/services/dependencies or billable cloud compute without approval.
- No production signing, merge, release, deployment or distribution without separate explicit authorization.
- The Analog Heritage design-system document is a specification, not proof of implementation or device validation. PR #9 is a first visual treatment, not a complete redesign.
- The supplied hand-drawn JMT waveform logo source image is not present in the PR #9 task/repository source; do not substitute upstream Logo.png or claim logo asset completion. Acquire the original bytes before vectorization or platform asset work.
- Do not claim audio quality, hi-res, lossless, bit-perfect or VU measurement without matching signal/output evidence.

## Verified EIRS lessons

- LESSON-CI-CONTRACT-ORDER-001: implement and test a CLI contract before updating workflow callers.
- LESSON-GITHUB-API-TOKEN-001: use the workflow token with least-privilege actions:read for GitHub Actions evidence checks.
Search the lesson index and inspect its evidence before applying lessons to a new defect.

## Rollback and exact next action

Rollback only focused commits on their respective feature branches; preserve main, historical evidence and unrelated PR work.

Exact next action: poll the queued PR #12 workflows for head 0ec804b8fda1e571c675be4cb06ed6dc1fb93152. If they complete, record their actual conclusions. The next source-level gate is real-phone Smart Mix validation; without device evidence, keep the task in progress and unverified. Investigate the PR #5/#6 base-SHA discrepancy before changing that stack. Keep all PRs draft/unmerged unless separately authorized.
