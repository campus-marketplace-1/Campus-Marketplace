# Demo Script – Campus Marketplace (Dec 15)

Length: 5 minutes maximum. Target in rehearsal: 4:30, so there is a buffer. Presenters and timing can change after the team check-in.

## Storyline
1. Problem: students need a simple, safe place to list and find second-hand items.
2. Our approach: a small Java app built with a safe team workflow (DevSecOps).
3. Live demo of the app and of the workflow.
4. What we learned.

## Parts and presenters
| Part | Time | Presenter |
|------|------|-----------|
| 1. Problem and project overview | 0:45 | 孫志綸 (PM) |
| 2. App demo: items, roles, feature toggles | 2:00 | 林柏諺 |
| 3. Workflow and security demo | 1:45 | 林冠瑜 |
| 4. What we learned and wrap-up | 0:30 | all |

## Demo steps

### Part 2 – App
- [ ] Run the app with the feature flags OFF and show the output.
- [ ] Turn a flag ON in `flags.json` (AI product description or personalized recommendation) and run again.
- [ ] Role check with a small demo entry point in App: a Student can do the student action, an Administrator can do the admin action, a Student cannot do the admin action (entry point by 林冠瑜, due Dec 8; if it is not ready, skip this step).
- [ ] (Optional, cut this first if we run over) List and browse items, if finished by Dec 11.

### Part 3 – Workflow and security
- [ ] Branch rules: a pull request is required; a direct push to `main` is blocked.
- [ ] A pull request with a review comment and the fix (for example PR #16).
- [ ] CI: Maven CI runs on every PR; the test report is uploaded as an artifact (`surefire-test-report`).
- [ ] A broken test turns the required check red and blocks the merge (show the saved screenshot of the demo PR #22).
- [ ] Dependabot: show the update PRs (#4 to #8) and the CI warning that went from 2 to 1.

## Backup plan
- Record a short screen video of Part 2 and Part 3 by Dec 13.
- Keep screenshots of the key pages (PR #16, CI run, artifact, failing-test PR #22).

## Open questions (to confirm with the team and the teacher)
- Exact demo length and format (live, video, or both).
- What the teacher wants to see most (features, workflow, security, teamwork).
