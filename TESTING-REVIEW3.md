# Review 3 Testing Status and Execution Guide

## Added unit tests
- `auth-service`: registration, password hashing, duplicate registration, invalid login.
- `exam-service`: exam create/list/not-found/update/delete; existing `QuestionServiceTest` covers question create/find/update/delete and missing exam.
- `submission-service`: validation and persistence of submitted answers when the evaluation service is unavailable; student lookup.
- `evaluation-service`: evaluation lookup and repository delegation.

These are Mockito/JUnit unit tests. They do not replace end-to-end tests against MySQL/Eureka.

## Run unit tests
From each service folder run `mvnw.cmd test` on Windows (or `./mvnw test` on macOS/Linux). Run each service separately.

## Integration testing still required
Run each service with a test profile and isolated test database (prefer Testcontainers MySQL, or H2 only after confirming entity/schema compatibility). Exercise HTTP endpoints and persistence through the actual controller, service and repository layers. Do not point tests at the developer's real databases.

## Contract testing still required
The current project does not include Spring Cloud Contract or Pact dependencies and this package does not claim contract tests are implemented. Before adding executable provider/consumer contract tests, agree and freeze these API contracts: Auth `/auth/register`, `/auth/login`; Exam `/exams`, `/exams/{id}`, `/exams/{examId}/questions`, `/exams/{examId}/questions/{questionId}`; Submission `/submissions`, `/submissions/student/{studentId}`, `/submissions/exam/{examId}`; Evaluation `/evaluations/evaluate/{studentId}/{examId}`, `/evaluations/{id}`, `/evaluations/student/{studentId}`. Capture required headers, JSON fields, status codes and error bodies from the running services, then implement provider verification and consumer stubs.

## Important
No test suite has been executed in this environment. Run the commands in STS/Maven locally and share any failure output for targeted fixes. Passing unit tests alone does not prove integration or contract testing is complete for the Review 3 rubric.
