# Software Testing Semester Project Report

## Cover Information

- Course: Software Testing (2010031410)
- Milestone: 2 (Cumulative)
- Group number: N/A
- Student names and IDs: Majdaldeen Alqarouti 2433120 | Ahmad Abdullah 2433053 | Ahmad Hiasat 2438424
- Repository URL: https://github.com/AhmadelFalco/JSV
- Final commit hash: c28a094af4babdc79b28b63a5a27f883fecff7c2

## 1. System and Test Scope

The system implements a Ticket Booking workflow (`BookingManager`) extended in Milestone 2 with a `DiscountCalculator` and `CustomerType` enum. It processes requests, validates them, checks event availability, calculates the customer discount (0–15%) using integer division, charges the discounted final amount via `IPaymentGateway`, saves bookings, and sends confirmations. As required, no GUI, database, or real external integrations were implemented; external dependencies are mocked using Mockito.

### How `DiscountCalculator` Extends the Booking Workflow (Milestone 2)

In Milestone 2, `BookingRequest` was extended with three customer attributes (`customerType`, `totalOrdersInLastYear`, and `subscribedToNewsletter`) while retaining a backward-compatible constructor defaulting to `(CustomerType.NEW, 0, false)`. `BookingManager` now receives a `DiscountCalculator` (with a default constructor overload for Milestone 1 compatibility) and computes the final charge right before invoking `IPaymentGateway.processPayment(...)`:

- `subtotalInCents = ticketQuantity * pricePerTicketInCents`
- `discountInCents = (subtotalInCents * discountPercentage) / 100` (integer division discards fractional cents, e.g., `505 * 7 / 100 = 35`)
- `finalAmountInCents = subtotalInCents - discountInCents`

The rest of the Milestone 1 workflow (validation, sold-out check, payment failure handling, saving, and confirmation) remains unchanged.

## 2. Milestone 1: Design and Testability

The `BookingManager` uses **Constructor Dependency Injection**. It receives `IPaymentGateway`, `INotificationService`, and `IEventRepository` through its constructor. This design improves testability because it allows us to inject Mockito test doubles (mocks) during unit testing, isolating the manager's logic from external systems. We can easily control return values (stubbing) and verify interactions.

## 3. Milestone 1: TDD Evidence

### Behavior 1 (M1-US1: Successful Booking)

- Red commit: 0648259
- Green commit: 6759288
- Refactor commit, if applicable: N/A
- Short explanation: We wrote a failing test (`BookingManagerTest`) for a successful booking expecting interactions with mocks. It failed to compile due to missing classes. The minimum implementation created the interfaces and `BookingManager` logic, making the test pass.

### Behavior 2 (M1-US2: Invalid Request)

- Red commit: b9908b6
- Green commit: 0e6699c
- Refactor commit, if applicable: c2978a1
- Short explanation: We added a parameterized test for invalid inputs. It failed because the manager did not validate requests. The implementation added validation logic, which made the test pass. Later, we extracted the validation logic into a separate `validateRequest` helper method (Refactor) to improve code readability while keeping tests passing.

## 4. Limitation of Mocking

Mocks do not verify real integration. A mock will always respond with the programmed behavior regardless of the real system's state. Therefore, unit tests with mocks might pass, but the actual application could still fail due to API changes, network issues, or database constraints.

## Section 5 — Milestone 2: Input Space Model (ISP)

To systematically test `DiscountCalculator.calculateDiscount(CustomerType, int, boolean)`, the input domain is partitioned into disjoint and complete blocks across all three parameters using Interface-Based and Functionality-Based Input Space Partitioning (ISP).

### Characteristics and Partition Blocks

1. **Characteristic C1: `customerType` (`CustomerType`)**
    - **Block C1-B1 (Valid):** `NEW` (+0% bonus)
    - **Block C1-B2 (Valid):** `REGULAR` (+3% bonus)
    - **Block C1-B3 (Valid):** `PREMIUM` (+5% bonus)
    - **Block C1-B4 (Invalid):** `null` (triggers `IllegalArgumentException`)
    - *Completeness & Disjointness:* Covers every possible enum constant defined in `CustomerType` plus the `null` reference; no two blocks overlap.

2. **Characteristic C2: `totalOrdersInLastYear` (`int`)**
    - **Block C2-B1 (Invalid):** `< 0` — negative order count, boundary value `-1` (triggers `IllegalArgumentException`)
    - **Block C2-B2 (Valid — Non-Loyal):** `0..9` — fewer than 10 orders (+0% loyalty bonus), boundary values `0` (lower boundary) and `9` (upper boundary)
    - **Block C2-B3 (Valid — Loyal):** `>= 10` — 10 or more orders (+5% loyalty bonus), boundary value `10` (threshold boundary)
    - *Completeness & Disjointness:* Partitions the entire integer range $(-\infty, -1] \cup [0, 9] \cup [10, +\infty)$ into mutually exclusive intervals with explicit off-point and on-point boundary values (`-1`, `0`, `9`, `10`).

3. **Characteristic C3: `subscribedToNewsletter` (`boolean`)**
    - **Block C3-B1 (Valid):** `true` (+2% newsletter bonus)
    - **Block C3-B2 (Valid):** `false` (+0% newsletter bonus)
    - *Completeness & Disjointness:* Exhaustively partitions the boolean domain `{true, false}` into two disjoint blocks.

| Characteristic | Block ID | Partition Definition | Validity | Boundary / Representative Values | Expected Effect |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `customerType` | C1-B1 | `CustomerType.NEW` | Valid | `NEW` | `+0%` |
| `customerType` | C1-B2 | `CustomerType.REGULAR` | Valid | `REGULAR` | `+3%` |
| `customerType` | C1-B3 | `CustomerType.PREMIUM` | Valid | `PREMIUM` | `+5%` |
| `customerType` | C1-B4 | `null` | Invalid | `null` | Throws `IllegalArgumentException` |
| `totalOrdersInLastYear` | C2-B1 | `< 0` | Invalid | `-1` (boundary), `-5` | Throws `IllegalArgumentException` |
| `totalOrdersInLastYear` | C2-B2 | `0..9` (Non-loyal) | Valid | `0` (min), `5` (mid), `9` (max) | `+0%` |
| `totalOrdersInLastYear` | C2-B3 | `>= 10` (Loyal) | Valid | `10` (threshold), `15` | `+5%` |
| `subscribedToNewsletter` | C3-B1 | `true` | Valid | `true` | `+2%` |
| `subscribedToNewsletter` | C3-B2 | `false` | Valid | `false` | `+0%` |

---

## Section 6 — Constraints and Infeasible Combinations

### 1. Domain Constraint: `(customerType == NEW, totalOrdersInLastYear >= 10)`
- **Infeasibility Rationale:** By business definition, a `NEW` customer represents a newly onboarded user who has not yet reached loyal order volume (`>= 10` orders in the last year). Allowing `CustomerType.NEW` with `totalOrdersInLastYear >= 10` contradicts the customer lifecycle rules.
- **System Enforcement:** `DiscountCalculator.calculateDiscount` explicitly guards against this infeasible state and throws an `IllegalArgumentException` whenever `customerType == CustomerType.NEW && totalOrdersInLastYear >= 10`.
- **Impact on Combinatorial Design:** Because `(NEW, >= 10)` cannot produce a valid discount percentage, both combinations `(NEW, >= 10, true)` and `(NEW, >= 10, false)` are excluded from the valid pair-wise table and verified as dedicated negative/exception test cases.

### 2. Handling of Invalid Input Blocks (`customerType == null`, `totalOrdersInLastYear < 0`)
- Invalid blocks (`C1-B4: null` and `C2-B1: < 0`) are excluded from the valid pair-wise test table to prevent error-masking (where an early validation exception prevents testing downstream discount rules) and to avoid unnecessary Cartesian explosion.
- Each invalid partition and infeasible constraint is isolated and tested separately using single-fault exception test cases expecting `IllegalArgumentException`:
    - `calculateDiscount(null, 0, false)` $\rightarrow$ `IllegalArgumentException`
    - `calculateDiscount(REGULAR, -1, true)` $\rightarrow$ `IllegalArgumentException` (boundary `-1`)
    - `calculateDiscount(NEW, 10, false)` $\rightarrow$ `IllegalArgumentException` (infeasible combination boundary `10`)

---

## Section 7 — Pair-Wise Test Set

### Feasible Valid Pair-Wise Test Table

Restricting the model to valid blocks (`C1 ∈ {NEW, REGULAR, PREMIUM}`, `C2 ∈ {0..9, >=10}`, `C3 ∈ {true, false}`) produces $3 \times 2 \times 2 = 12$ total combinations. Removing the 2 infeasible combinations `(NEW, >=10, true)` and `(NEW, >=10, false)` leaves **10 feasible combinations** and **15 feasible pairs**:
- `(C1, C2)` valid pairs (5): `(NEW, 0..9)`, `(REGULAR, 0..9)`, `(REGULAR, >=10)`, `(PREMIUM, 0..9)`, `(PREMIUM, >=10)`
- `(C1, C3)` valid pairs (6): `(NEW, true)`, `(NEW, false)`, `(REGULAR, true)`, `(REGULAR, false)`, `(PREMIUM, true)`, `(PREMIUM, false)`
- `(C2, C3)` valid pairs (4): `(0..9, true)`, `(0..9, false)`, `(>=10, true)`, `(>=10, false)`

The following **6 test cases** achieve **100% Pair-Wise (2-way) Coverage** across all 15 feasible pairs while incorporating boundary values (`0`, `9`, `10`):

| Test ID | `customerType` (C1) | `totalOrdersInLastYear` (C2) | `subscribedToNewsletter` (C3) | Calculation Breakdown | Expected Discount (`int`) | Newly Covered Feasible Pairs |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| **PW-1** | `NEW` | `0` (`0..9`) | `true` | `5 (base) + 0 (NEW) + 0 (non-loyal) + 2 (news)` | `7` | `(NEW, 0..9)`, `(NEW, true)`, `(0..9, true)` |
| **PW-2** | `NEW` | `9` (`0..9`) | `false` | `5 (base) + 0 (NEW) + 0 (non-loyal) + 0 (no news)` | `5` | `(NEW, false)`, `(0..9, false)` |
| **PW-3** | `REGULAR` | `10` (`>=10`) | `true` | `5 (base) + 3 (REGULAR) + 5 (loyal) + 2 (news)` | `15` | `(REGULAR, >=10)`, `(REGULAR, true)`, `(>=10, true)` |
| **PW-4** | `REGULAR` | `0` (`0..9`) | `false` | `5 (base) + 3 (REGULAR) + 0 (non-loyal) + 0 (no news)` | `8` | `(REGULAR, 0..9)`, `(REGULAR, false)` |
| **PW-5** | `PREMIUM` | `10` (`>=10`) | `false` | `5 (base) + 5 (PREMIUM) + 5 (loyal) + 0 (no news)` | `15` | `(PREMIUM, >=10)`, `(PREMIUM, false)`, `(>=10, false)` |
| **PW-6** | `PREMIUM` | `9` (`0..9`) | `true` | `5 (base) + 5 (PREMIUM) + 0 (non-loyal) + 2 (news)` | `12` | `(PREMIUM, 0..9)`, `(PREMIUM, true)` |

### Justification of Pair Coverage and Redundancy Removal
- **100% Pair-Wise Coverage in 6 Rows:** Every feasible pair across `(C1, C2)`, `(C1, C3)`, and `(C2, C3)` (15 valid pairs in total) appears at least once in `PW-1` through `PW-6`.
- **Redundant Rows Removed:** Out of the 10 feasible combinations, 4 combinations—`(REGULAR, 0..9, true)`, `(REGULAR, >=10, false)`, `(PREMIUM, 0..9, false)`, and `(PREMIUM, >=10, true)`—were omitted from the base pair-wise set because every pair they contain is already covered by `PW-1` through `PW-6`, reducing the valid combinatorial test suite by 40% (from 10 to 6 tests) without losing 2-way interaction coverage. *(Note: `(PREMIUM, >=10, true)` is additionally recommended as a supplementary boundary test specifically for the `Math.min(17, 15)` cap rule).*


## 8. Limitation of Pair-Wise Testing

Although Pair-wise Testing ensures that every possible pair of input parameter values is covered, it does not guarantee that all defects will be detected. Some defects may only occur due to interactions between three or more parameters (higher-order interactions). Therefore, Pair-wise Testing may miss certain defects that require specific combinations of three or more input values to trigger.

## 9. Team Contribution Matrix

# Team Contribution Matrix

| Student name and ID            | Main responsibilities | Key files or report sections | Representative commit hashes | Contribution confirmed by team |
|--------------------------------|---|---|---|---|
| Majdaldeen Alqarouti / 2433120 | Implemented M1-US1 & M1-US4. Documentation & Fixing issues. | `BookingManagerTest.java`, `BookingManager.java`, `PaymentFailedException.java` | 0648259, bbf3eaf | Yes |
| Ahmad Abdallah / 2433053       | Implemented M1-US2. Documentation & Fixing issues. | `BookingManagerTest.java`, `BookingManager.java` | b9908b6, 0e6699c | Yes |
| Ahmad Hiasat / 2438424         | Implemented M1-US3. Documentation & Fixing issues. | `BookingManagerTest.java`, `BookingManager.java` | 2554e7a, 3e8c41f | Yes |


## Appendix A: AI Use Log

# AI Use Log

| Date | Tool        | Purpose and prompt summary | Files or sections affected | How the output was checked | Decision |
|---|-------------|---|---|---|----------|
| 2026-11-28 | deepseek    | Explain TDD concepts and suggest Mockito test skeletons | `BookingManagerTest.java` | Tests were executed and verified via command line (`mvn clean test`). | Modified |
| 2026-11-28 | antigravity | Help in structuring the project report and documentation | `REPORT_TEMPLATE.md`, `SUBMISSION_MANIFEST.txt` | Content was reviewed and adjusted to match project requirements. | modified |

[//]: # (# Software Testing Semester Project Report)

[//]: # ()
[//]: # (## Cover Information)

[//]: # ()
[//]: # (- Course:)

[//]: # (- Milestone:)

[//]: # (- Group number:)

[//]: # (- Student names and IDs:)

[//]: # (- Repository URL:)

[//]: # (- Final commit hash:)

[//]: # ()
[//]: # (## 1. System and Test Scope)

[//]: # ()
[//]: # (Briefly describe the implemented scope and what is intentionally excluded.)

[//]: # ()
[//]: # (## 2. Milestone 1: Design and Testability)

[//]: # ()
[//]: # (Briefly describe the design and explain how constructor dependency injection supports testing.)

[//]: # ()
[//]: # (## 3. Milestone 1: TDD Evidence)

[//]: # ()
[//]: # (For at least two behaviors, record the relevant commit hashes and briefly explain the Red, Green, and Refactor stages.)

[//]: # ()
[//]: # (### Behavior 1)

[//]: # ()
[//]: # (- Red commit:)

[//]: # (- Green commit:)

[//]: # (- Refactor commit, if applicable:)

[//]: # (- Short explanation:)

[//]: # ()
[//]: # (### Behavior 2)

[//]: # ()
[//]: # (- Red commit:)

[//]: # (- Green commit:)

[//]: # (- Refactor commit, if applicable:)

[//]: # (- Short explanation:)

[//]: # ()
[//]: # (## 4. Limitation of Mocking)

[//]: # ()
[//]: # (Provide one concise, technically accurate limitation or risk.)

[//]: # ()
[//]: # (## 5. Milestone 2: Input Space Model)

[//]: # ()
[//]: # (Identify the characteristics, blocks, and boundaries. Show that the blocks are disjoint and complete.)

[//]: # ()
[//]: # (## 6. Constraints and Infeasible Combinations)

[//]: # ()
[//]: # (Document the required constraints and explain how invalid inputs are handled.)

[//]: # ()
[//]: # (## 7. Pair-Wise Test Set)

[//]: # ()
[//]: # (Present the final feasible rows and briefly justify pair coverage and removed redundancy.)

[//]: # ()
[//]: # (## 8. Limitation of Pair-Wise Testing)

[//]: # ()
[//]: # (Provide one concise, technically accurate limitation.)

[//]: # ()
[//]: # (## 9. Team Contribution Matrix)

[//]: # ()
[//]: # (Insert or copy the completed contribution matrix.)

[//]: # ()
[//]: # (## Appendix A: AI Use Log)

[//]: # ()
[//]: # (Include this appendix only when material AI use is declared. Use the provided AI log template.)
