# Campus Marketplace - Demo Test Checklist

## 1. Test Environment

- Java: 25 (compiler target: Java 21)
- Maven: 3.10.2
- OS: Windows 11

## 2. Feature Toggle Testing

Configuration file: `src/main/resources/flags.json`

After changing the configuration, run:

```bash
mvn clean compile
java -cp target/classes com.campusmarketplace.App
```

| ID | AI Description | Recommendation | Expected Result | Status |
|---|---|---|---|---|
| TC01 | OFF | ON | Manual description and matching recommendations | PASS |
| TC02 | ON | OFF | Generated description without recommendations | PASS |
| TC03 | ON | ON | Generated description and matching recommendations | PASS |
| TC04 | OFF | OFF | Manual description without recommendations | PASS |

## 3. Automated Unit Testing

Run:

```bash
mvn clean verify
```

| Test Suite | Tests | Status |
|---|---:|---|
| Existing tests | 32 | PASS |
| AiDescriptionServiceTest | 3 | PASS |
| RecommendationServiceTest | 7 | PASS |
| Total | 42 | PASS |

- Failures: 0
- Errors: 0
- Skipped: 0

## 4. Known Issue and Solution

Existing FeatureToggleTest cases expect the default
feature flag values. Changing these values may cause
configuration-dependent tests to fail.

Solution:
- Use `mvn clean compile` for manual toggle testing.
- Restore the default flags after manual testing.
- Run `mvn clean verify` to confirm all tests pass.

## 5. Demo Preparation

- [ ] Confirm the latest project version.
- [ ] Verify the application builds successfully.
- [ ] Demonstrate AI Description ON and OFF.
- [ ] Demonstrate Recommendation ON and OFF.
- [ ] Verify existing role-based access control.
- [ ] Restore the default feature configuration.
- [ ] Confirm all automated tests pass.

## 6. Current Limitations

- AI descriptions use template-based generation.
- Recommendations use keyword matching.
- No external AI API or machine learning model is required.
- Recommendations do not yet use actual browsing history.
