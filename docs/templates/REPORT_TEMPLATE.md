# Software Testing Semester Project Report

## Cover Information

- Course: Software Testing (2010031410)
- Milestone: 1
- Group number: N/A
- Student names and IDs: Majdaldeen Alqarouti 2433120 | Ahmad Abdullah 2433053 | Ahmad Hiasat 2438424
- Repository URL: https://github.com/AhmadelFalco/JSV
- Final commit hash: N/A

## 1. System and Test Scope

The system implements a Ticket Booking workflow (`BookingManager`). It processes requests, validates them, checks availability, processes payments, saves bookings, and sends confirmations. As required, no GUI, database, or real external integrations were implemented; dependencies are mocked using Mockito.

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

## 5. Milestone 2: Input Space Model

(N/A for Milestone 1 - To be completed in Milestone 2)

## 6. Constraints and Infeasible Combinations

(N/A for Milestone 1 - To be completed in Milestone 2)

## 7. Pair-Wise Test Set

(N/A for Milestone 1 - To be completed in Milestone 2)

## 8. Limitation of Pair-Wise Testing

(N/A for Milestone 1 - To be completed in Milestone 2)

## 9. Team Contribution Matrix

[انسخ جدول المساهمات هنا - من ملف TEAM_CONTRIBUTION_MATRIX.md]

## Appendix A: AI Use Log

[انسخ سجل الـ AI هنا - من ملف AI_USE_LOG.md]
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
