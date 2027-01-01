# Latest authoritative handoff — 2 January 2027

This section supersedes older handoff state below for the listening-history retry task. Older records remain historical.

- Canonical repository: `hk1911369-eng/JMT-Music`; default branch: `main` at `7fea3d11b6e76d142ff78ce36fd24034c820cac0`.
- Active branch: `fix/listening-history-retry-persistence`; source/test candidate `f922038c7c59f6f21003a417055e7d9f5f6c2461` passed all EIRS, Android/Go and Android TV workflows. Current PR head at this handoff is `c22671f5b0fea55a6a36f7894821138053203b02`, three metadata-only commits after that verified source/test candidate; no workflows were returned for the metadata-only head.
- PR #15: https://github.com/hk1911369-eng/JMT-Music/pull/15 — open, draft, unmerged; based on PR #14 branch at `1de353ae17ad8b90a45d79a30e2bb40b1d2368cc`.
- Task: `JMT-MUSIC-LISTENING-HISTORY-RETRY-001`; capsule: `.jmt/task-capsules/JMT-MUSIC-LISTENING-HISTORY-RETRY-001.json`.
- Implementation: pending monthly snapshots survive failed writes and are retried on a later flush; newer snapshots supersede older ones; month rollover retains the retired month; restore is serialized against background writes and invalidates queued pre-restore snapshots.
- Focused JVM tests cover pending retention, snapshot supersession, restore invalidation and independent months.
- EIRS lesson index `.jmt/lessons.json` was inspected. The indexed lessons concern CI command ordering and GitHub API token scope; neither applies to this persistence task.
- Exact-head CI on `f922038c7c59f6f21003a417055e7d9f5f6c2461`: EIRS run `53185690614`, job `164699318429` — passed. Check run `53185690638`: Android job `164699376862` passed unit tests and dev APK build; Go job `164699376386` passed build, vet and tests. TV run `53185690633`, job `164699373166` — Android TV dev APK build passed.
- Android artifact: ID `18420232946`, `bitchord-dev-debug`, 373,228,799 bytes, GitHub SHA-256 `42eaaf34e61fd203a7280cdd5abd52b487428bc936c0ef2e2e11a375f0644ba7`.
- Android TV artifact: ID `18419823460`, `bitchord-tv-dev-debug`, 101,302,442 bytes, GitHub SHA-256 `a6a3bd3e596b2e685a61ed1ea7991208e4ca38097db14fd990af76e74050240c`.
- Android test-report and TV build-report uploads were skipped. Digests are GitHub-reported and were not independently recomputed.
- PR #15 has no submitted reviews or unresolved review threads at latest inspection. No physical-device validation or human review has been performed. No merge, signing, publishing, release, deployment or distribution is authorized.
- Known separate defect: `ListeningStats.importAll` still deletes existing bucket files before writing replacements and swallows per-bucket failures, so a partial restore can leave incomplete history. This was explicitly out of scope for PR #15.
- Exact next action: trace all backup/restore call sites and synchronization/lifecycle assumptions for `importAll`; create a separate transactional-import task only after its callers and file layout are established. Keep PR #15 draft/unmerged pending review and device validation.

# Latest authoritative handoff — 1 January 2027

This section supersedes older atomic-listening-history candidate SHAs, workflow IDs, artifact digests and next actions later in this file. Older sections remain as historical records and must not be read as the current PR #14 state.

- Canonical repository: `hk1911369-eng/JMT-Music`; default branch: `main`.
- Active branch: `fix/listening-history-atomic-write`.
- Verified source/test candidate: `4de70cff57030dd46d5b7c1750504b9740e02434`.
- Current PR branch head: the latest metadata-only handoff commit (query PR #14 for its exact live SHA before continuing); its parent at the last recorded inspection was `6399010319f995c9e922e74fb41c02f6502f04d6`. Handoff commits change only task capsules/documentation, not application source. Exact-head workflows for the metadata-only head were not returned; automated source/test evidence below applies to the source/test candidate `4de70cff...`.
- PR #14: https://github.com/hk1911369-eng/JMT-Music/pull/14 — open, draft, unmerged; base PR #13 at `c2fa4679fba93a9e6d062b93d6e60cbf7914adda`.
- Changed application files: `AtomicBucketFile.kt`, `ListeningStats.kt`, `AtomicBucketFileTest.kt`. Handoff updates change only task metadata/documentation, not application source.
- The atomic writer requires same-directory atomic replacement, never pre-deletes the old bucket, calls the persistence callback only after replacement, and cleans up temporary files. Three regression tests cover successful replacement, simulated replacement failure, and unsupported atomic replacement.
- EIRS: run `53147328759`, job `164578464623` — passed capsule/evidence/lesson validation, EIRS tests and live evidence-reference verification.
- Android + Go: run `53147328729`; Android job `164578522229` — unit tests and dev APK build passed; Go job `164578522588` — `go build ./...`, `go vet ./...`, `go test ./...` passed.
- Android TV: run `53147328754`, job `164578452348` — dev APK build and upload passed.
- Android artifact: ID `18405705779`, `bitchord-dev-debug`, 373,220,932 bytes, GitHub SHA-256 `e72c01abdbc5df8b16dfd503608f6e9024dc6c938c016ca5def505149f14cea6`.
- Android TV artifact: ID `18405400957`, `bitchord-tv-dev-debug`, 101,296,037 bytes, GitHub SHA-256 `bd721411143586809180d81d1db20e4baf141527025ff5f92361eee2cf4baead`.
- Android test-report upload and TV build-report upload were skipped. Artifact digests are GitHub-reported, not independently recomputed.
- PR #14 has no submitted reviews or unresolved review threads at latest inspection. No physical-device validation has been performed. No merge, signing, publishing, release, deployment or distribution is authorized.
- Exact next action: obtain human review, then perform device-level validation of persistence failure behavior and the dependent Smart Mix invalidation flow. Keep PR #14 draft/unmerged until review and device evidence are recorded.

# JMT Music — Current Work State

Last refreshed: 1 January 2027 (Asia/Dhaka)
Canonical repository: https://github.com/hk1911369-eng/JMT-Music
Former repository name: hk1911369-eng/BitChord
Upstream: kushagrasinghx/BitChord
Default branch: main
Main SHA: 7fea3d11b6e76d142ff78ce36fd24034c820cac0

## Active follow-up task

Task: JMT-MUSIC-SMART-MIX-LIVE-HISTORY-001
Branch: fix/smart-mix-live-history-invalidation
Base: PR #12 at 50160db92e16f946a572de2375b9f9facae362b5
Objective: make local listening-history changes observable while the Smart Mix sheet remains open, so a stale preview is invalidated without requiring a library-page refresh.
Scope: ListeningStats revision signal, LocalSmartMixSheet observation, focused regression coverage, task capsule and handoff only. No playback/queue/provider/network/dependency/package/signing changes.
Implementation commit: 4d3bc5aaa692bcf63601d708dc8f49bf5a1a1a58
Status: source and regression test committed; not yet CI-verified.

## Current active task

Task: JMT-MUSIC-SMART-MIX-PREVIEW-FRESHNESS-001
PR: #12 — https://github.com/hk1911369-eng/JMT-Music/pull/12
Branch: fix/smart-mix-stale-preview
Previous handoff head before this refresh: dda444656f2f810928f015f7cef6c9cfa953ab00
Base: feat/local-smart-mix-ui-queue at 01034791372d4df2d4defd72cb723b3deaa0be54 (PR #7)
Source/test candidate: 5bb92840b1ef99c2af203858cb3d23f5215f283a
Status: open, draft, unmerged.

The implementation binds each generated preview to its candidate snapshot and source revision. Preview and queue actions are exposed only while both remain current. Composer-control edits alone do not invalidate a preview. Focused regression tests cover unchanged candidates, changed local history and changed source revision.

### Verification evidence

The source/test candidate 5bb92840b1ef99c2af203858cb3d23f5215f283a has successful automated evidence:
- EIRS run 51529272491, job 159251446687 — passed.
- Check run 51529272494 — Android job 159251539210 passed unit tests and dev APK build; Go job 159251539699 passed build, vet and tests.
- TV run 51529272479, job 159251550453 — passed.
- Android dev artifact 17746445502, 373,215,134 bytes, SHA-256 3d951d61545d75e279a8a978a0e5a9176b1acb6326f0dd589fde93a68461524c.
- Android TV dev artifact 17745161885, 101,287,639 bytes, SHA-256 07edb1bf4d1eaa174df2bec84daf9aca5706794bff05484c8f0d302e4f69ddf6.

The handoff-only commit 520944cddbb421f646e60252234ee645194d6da4 had EIRS run 52821586537, Check run 52821586193 and TV run 52821586231 queued at the first poll. All three runs later completed with conclusion cancelled at 2026-12-30T19:22:00Z after a subsequent documentation commit; cancellation is not a test failure. The later handoff-only commit dda444656f2f810928f015f7cef6c9cfa953ab00 has no check-runs or workflow runs returned at the latest poll. Neither handoff commit changed source code. No pass/fail result is claimed for either handoff-only commit.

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
- #5 Gradle CI timeouts; head bcf27b2ada147b3f6a53fd19cc467ca476f3015f; based on fix/eirs-canonical-identity-base.
- #6 product expectations; head f109cf31a7f9753144076d9999aed731a3b9f6d4; based on fix/eirs-canonical-identity-base.
- #7 Smart Mix UI/queue; head 01034791372d4df2d4defd72cb723b3deaa0be54; based on PR #3.
- #8 Analog Heritage design system; head 81b8af56a45de71f8dc7432d5d19bd0dade58db8; based on PR #6.
- #9 Analog Heritage Now Playing first visual prototype; head 5fb44b080f85a0710fc8b3a8e3f03da3f3cfe815; based on PR #8.
- #10 parallel EIRS identity repair; head 22203d97c63f2100460d28da8ba4598d47bde1d2; based on PR #9.
- #11 EIRS identity repair described above.
- #12 Smart Mix preview freshness described above.
PR #4 remains open, draft and unmerged; live GitHub pull request API confirmed `state=open`, `draft=true`, `merged_at=null` on 31 December 2026. Earlier handoff text claiming it was merged was incorrect. No PR #11 or #12 reviews or inline review comments were returned. No merge, signing, publishing, release, deployment or distribution was performed or authorized.

### PR #5/#6 base comparison

PR #5 and PR #6 were created against fix/eirs-canonical-identity-base at d5613a8c0aca22aa678f49918f6f86d32c70d19f. That branch now points to 9e6c754e6db42873645378e8cfce8506146b0651. A fresh GitHub compare confirms the newer base is three commits ahead and zero behind the older SHA; all three commits are documentation/handoff-only changes:
- b6d5672282d6aa6e6f3d98eda0ae78a9e8bceb8f
- 542cb88991073ef02718a9d329c0aa3702cb792d
- 9e6c754e6db42873645378e8cfce8506146b0651

Comparing the current base with PR #5 and PR #6 heads reports three commits behind in each case. Their visible diffs are limited to their scoped workflow/task/handoff or product-expectations files; the EIRS source/test repair is already present in the shared history. This is a documentation-only stack divergence, not evidence of missing EIRS code. Do not retarget, rewrite or merge the branches without a separate full stack review.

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

Rollback only the documentation/handoff commits on `fix/smart-mix-stale-preview`; preserve source/test candidate `5bb92840b1ef99c2af203858cb3d23f5215f283a`, PR #7 and main. PR #12 base remains `01034791372d4df2d4defd72cb723b3deaa0be54`. The recent PR #12 head before this consolidated handoff commit was `ac31d871b8d1c28c61983b3fe0c107af2fc899a9`. These handoff-only changes touch documentation/task metadata only; no application source changed.

At the time this handoff was prepared, the current parent head `ac31d871b8d1c28c61983b3fe0c107af2fc899a9` had these exact-head runs queued:
- EIRS run `52826834456`, job `163526250783`.
- Check run `52826834422`, Android job `163526249676`, Go job `163526250406`.
- TV run `52826834421`, job `163526249815`.
All jobs had no runner assigned, no steps and no conclusions. This consolidated handoff commit advances the PR head, so these parent-SHA runs may be cancelled by the workflow concurrency policy; they do not verify the resulting head. Query the live PR #12 head and its newly triggered workflows before claiming any result.

Earlier docs-only PR #12 runs on `ea8cc23e39186bfcb4a394d625fdcca772aa92ee` (EIRS `52826091251`, Check `52826091322`, TV `52826091233`) were cancelled after a subsequent branch push. The previous run family on `b20d162...` was also cancelled after later pushes. Cancellation is not a test failure. Repeated handoff-only pushes while checks are queued have caused avoidable cancellations; stop further branch writes until exact-head checks settle.

The last source-changing candidate remains `5bb92840b1ef99c2af203858cb3d23f5215f283a`, with the successful EIRS, Android/Go and TV CI evidence and artifact checksums recorded above. That evidence does not verify subsequent documentation-only heads. No physical-device or listening validation has been performed. PR #12 remains open/draft/unmerged. No merge, signing, release, publishing, deployment or distribution is authorized.

Exact next action: read the live PR #12 head SHA, list workflow runs for that exact SHA, and inspect runner assignment, job conclusions and artifacts. Do not push another PR-head commit while those runs are pending. If the queue remains blocked, report the observable GitHub Actions scheduling delay without guessing its root cause. After CI settles, record the exact outcome in the handoff without another unnecessary commit. Then pursue real-phone Smart Mix acceptance: permission transitions, source refresh invalidation, preview editing/regeneration, Add to Queue, Play Next, Play Mix, undo after intervening queue edits, process recreation, accessibility and actual listening. Keep PR #12 draft/unmerged until evidence and review support the next decision.


## Active follow-up — atomic listening-history persistence

Task: `JMT-MUSIC-LISTENING-HISTORY-ATOMIC-WRITE-001`
Branch: `fix/listening-history-atomic-write`
Base: PR #13 at `c2fa4679fba93a9e6d062b93d6e60cbf7914adda`

Source inspection found a destructive fallback in `ListeningStats.write()`: after the first rename failed, it deleted the existing monthly JSON file before retrying the replacement. If the second rename also failed, the prior history was lost; the code nevertheless incremented the data version and local Smart Mix history revision. The EIRS lesson index was reviewed; its two verified lessons concern CI command ordering and GitHub API token scope, neither applies to this filesystem failure. No unrelated lesson was applied.

The focused repair delegates replacement to a same-directory temporary-file helper, prefers an atomic filesystem move, and never pre-deletes the destination. Persistence version/revision callbacks run only after the move succeeds. Regression tests cover successful replacement and a simulated replacement failure that must preserve the previous file and suppress the callback. Monthly JSON format remains unchanged.

Candidate: `db9dc61c1b13247bb59113d2a8b9d4c5a3db8561` on `fix/listening-history-atomic-write`; PR #14 — https://github.com/hk1911369-eng/JMT-Music/pull/14 (open, draft, unmerged). PR base SHA: `c2fa4679fba93a9e6d062b93d6e60cbf7914adda` (PR #13).

Exact-head automated verification completed successfully on 1 January 2027:
- EIRS workflow run `53144072839`, job `164568166823` — success. Task capsule/evidence/lesson validation, EIRS tests and live GitHub evidence-reference verification all completed successfully.
- Check workflow run `53144072718`: Android job `164568166661` — unit tests and dev APK build passed; Go job `164568167033` — `go build ./...`, `go vet ./...` and `go test ./...` passed.
- TV workflow run `53144072728`, job `164568166987` — TV dev APK build passed.
- Android artifact `18403798736` (`bitchord-dev-debug`), 373,218,899 bytes, SHA-256 `76c39c63673357c5316da6f16d39c61aaea3e787f2aaa48e86b2bd8e231aa2a4`.
- TV artifact `18403167845` (`bitchord-tv-dev-debug`), 101,295,306 bytes, SHA-256 `104fbe32172887a1fe4407f36ea106dd02ad1988ed9486a1b6dc15e699dfc4c9`.
- Test-report upload steps were skipped in both Android and TV jobs; this is recorded, not treated as a test failure. No artifact checksums were independently recomputed from downloaded archives; the values above are GitHub's artifact digests.
- The PR diff contains the focused capsule/task-capsule updates, atomic file helper, ListeningStats integration, focused tests and handoff. The trailing-lambda compile defect was corrected with explicit named arguments and the corrected test file was read back from GitHub.

These results verify automated CI on the exact candidate SHA only. They do not establish physical-device behavior, data durability under device-specific filesystem failures, listening quality, or full release readiness. No physical-device test has been performed. No merge, signing, release, deployment or distribution is authorized.

Exact next action: inspect PR #14 reviews and unresolved review threads, then obtain human review and perform the documented device-level acceptance for local-history persistence and Smart Mix invalidation. Keep PR #14 draft/unmerged until review and device evidence are available.

Handoff metadata update: the branch head advanced after the verified source candidate to `d56350aa5fcfd8f56662a0795584004cde40f199` with a capsule-only commit recording the exact-head evidence above. The source/test candidate remains `db9dc61c1b13247bb59113d2a8b9d4c5a3db8561`; no application source changed in the capsule-only commit. No workflow run was returned for the capsule-only head, so the recorded CI evidence applies to the source/test candidate, not to a newly re-executed workflow on the metadata commit. PR #14 currently points to the capsule-only head and remains open/draft/unmerged.
