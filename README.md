# UML Project: Chess

## AI Usage disclosure
All AI generated code has to be marked as such and comply with [uni.lu AI usage guidelines](https://www.uni.lu/wp-content/uploads/sites/9/2025/09/22084834/guidelines-use-generative-ai-tools-for-learning-and-teaching-2025-09.pdf). AI generated code must also specify the github username of the author who generated the code.

## Setup

1. Clone the repo.
2. Open the project in NetBeans (Gradle is detected automatically) or VS Code (install the *Extension Pack for Java*).
3. Run `./gradlew build` to confirm everything compiles and tests pass.

## Common Commands

| Task | Command |
| --- | --- |
| Build | `./gradlew build` |
| Run tests | `./gradlew test` |
| Run app | `./gradlew run` |
| Check format | `./gradlew spotlessCheck` |
| Format code | `./gradlew spotlessApply` |
| Check style | `./gradlew checkstyleMain` |

## Code Style

- **Naming:** classes, interfaces, enums, and records in `PascalCase`; methods and variables in `camelCase`; constants in `UPPER_SNAKE_CASE`; packages in lowercase with no underscores; booleans with a question-style prefix (e.g., `isActive`).
- **Formatting:** 4-space indent, no tabs, lines under 100 characters, K&R braces, and braces on every `if`, even single-line ones. Run `spotlessApply` before committing.
- **Structure:** make fields `private`. Use interface types for declarations (e.g., `List<Order> orders = new ArrayList<>();`).
- **Errors:** never leave an empty `catch` block.