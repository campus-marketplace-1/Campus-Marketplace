# Campus Marketplace

A campus second-hand marketplace platform with secure authentication, product management, AI-powered product descriptions, and personalized recommendations.

## Features under experiment (behind feature toggles)
## Feature toggles
Both experimental features are controlled by flags in `flags.json` (added in issue #13). Each flag is a plain boolean: `true` turns the feature ON and `false` turns it OFF (this is also the kill switch). No application code has to change.

```json
{
  "aiProductDescription": true,
  "personalizedRecommendations": false
}
```

To test both states, change a flag in `flags.json`, run the application again and read the console output, which shows whether each feature is ON or OFF.
- **AI Product Description Generator** – helps sellers create listings faster.
- **Personalized Product Recommendation** – suggests products from browsing history and favorite categories.

## Team
| Member | GitHub | Role |
|---|---|---|
| 孫志綸 | sunl55859-hash | Project Manager |
| 林冠瑜 | Maple095 | Developer |
| 林柏諺 | littlelin015 | Designer / Operator / QA |

## Getting started
Requirements: Java 21 and Maven.

    mvn clean verify

## Contribution workflow
1. Pick an issue from the project board.
2. Create a branch from `main` (for example `feature/rbac-skeleton`).
3. Open a pull request using the PR template: link the issue (`Closes #N`), describe how you tested it, and request a review from a teammate.
4. A teammate reviews with specific comments (Blocking / Suggestion / Question / nit) and approves or requests changes.
5. After one approval and a passing CI check, merge the pull request.

Direct pushes to `main` are blocked. Never commit passwords, tokens or API keys.

## Continuous Integration (CI)

Every pull request runs the **Maven CI** workflow (`.github/workflows/maven-ci.yml`) with Java 21 and `mvn -B clean verify`.

- The check `Maven CI / build` is required: a pull request cannot be merged if it fails.
- After each run, the JUnit (Surefire) test report is uploaded as an artifact named `surefire-test-report`. To download it, open the workflow run and look under **Artifacts** on the Summary page.
- The report is uploaded even when a test fails, so the cause can be checked after the run.
- We checked this on purpose: a test changed to fail turned the check red and blocked the merge (see issue #18).
