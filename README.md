# Campus Marketplace

A campus second-hand marketplace platform with secure authentication, product management, AI-powered product descriptions, and personalized recommendations.

## Features under experiment (behind feature toggles)
## Feature toggles
Both experimental features are controlled by flags in `flags.json` (added in issue #13).
Set `"enabled"` to `true` to turn a feature ON and to `false` to turn it OFF (this is also the kill switch). No application code has to change.

```json
{
  "ai_product_description": { "enabled": true },
  "personalized_recommendation": { "enabled": false }
}
```

To test both states, change the flag, restart the application and check that the page shows the new feature (ON) or the standard product listing (OFF).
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
