# AI Use Log

| Date | Tool        | Purpose and prompt summary | Files or sections affected | How the output was checked | Decision |
|---|-------------|---|---|---|----------|
| 2026-11-28 | deepseek    | Explain TDD concepts and suggest Mockito test skeletons | `BookingManagerTest.java` | Tests were executed and verified via command line (`mvn clean test`). | Modified |
| 2026-11-28 | antigravity | Help in structuring the project report and documentation | `REPORT_TEMPLATE.md`, `SUBMISSION_MANIFEST.txt` | Content was reviewed and adjusted to match project requirements. | Modified |
| 2026-12-30 | deepseek    | Clarify ISP/pair-wise table reduction and JUnit 5 parameterized test structure for `DiscountCalculator` | `DiscountCalculator.java`, `DiscountCalculatorTest.java`, `REPORT_TEMPLATE.md` (Sections 5–8) | Reviewed all 15 feasible pairs manually and ran `./mvnw clean test` (all 27 tests pass). | Modified |
| 2026-12-31 | antigravity | Assist with `BookingRequest`/`BookingManager` discount integration, integer-division test, and final M2 packaging | `BookingRequest.java`, `BookingManager.java`, `BookingManagerTest.java`, `README.md`, `REPORT_TEMPLATE.md`, `SUBMISSION_MANIFEST.txt` | Reviewed code line by line, verified integer division and expected amounts, and ran `./mvnw clean test`. | Modified |

## Student responsibility

For every retained output, confirm that the team:

- checked it against the project requirements;
- executed and reviewed affected tests;
- verified expected results independently; and
- can explain and modify the submitted work.