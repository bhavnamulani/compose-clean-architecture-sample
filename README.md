# TechBrief — Compose Clean Architecture Sample

A small, original Android news reader using the public Hacker News Algolia API. Displays recent technology stories, caches the feed in Room, and supports local bookmarks. No API key is required.

**Status: initial implementation; [first GitHub Actions run](https://github.com/bhavnamulani/compose-clean-architecture-sample/actions/runs/50240563171) passed debug build, JVM unit tests, lint and instrumented-test APK compilation. Live API and emulator UI test execution remain unverified.**

## Architecture

```mermaid
flowchart TD
 UI[Compose / Navigation] --> VM[NewsViewModel]
 VM --> UC[Use cases]
 UC --> I[NewsRepository interface]
 I -. implemented by .-> R[RoomNewsRepository]
 R --> DB[(Room cache)]
 R --> API[Retrofit / OkHttp]
 DB -->|Flow| VM
```

| Layer | Details |
|---|---|
| Presentation | Compose Material 3, MVVM, StateFlow, Navigation Compose |
| Domain | Article, repository contract, refresh and bookmark use cases |
| Data | Retrofit, OkHttp, Room DAO, DTO mapping |
| Dependency injection | Hilt |
| Testing | JUnit + MockK use-case tests; Compose instrumented UI test |
| Automation | GitHub Actions debug build, JVM tests, lint, UI-test APK compilation |

Room is the source of truth; refreshing replaces non-bookmarked cache entries in a transaction, preserving saved stories. A failed fetch leaves the cache intact. No background sync or pagination is implemented.

## Run locally

Use JDK 17, Android SDK 35 and Gradle 8.9 (configure local Gradle in Android Studio; wrapper generation is pending).

```sh
gradle :app:assembleDebug
gradle :app:testDebugUnitTest
gradle :app:connectedDebugAndroidTest
```

The last command requires an emulator or device. CI compiles UI tests but does not execute the emulator suite. Check the Actions tab for actual results.

## Structure

- `domain/`: models, repository interface, use cases
- `data/`: API, database, repository implementation
- `di/`: Hilt modules
- `presentation/`: ViewModel and stateless Compose screen
- `app/src/test/` and `app/src/androidTest/`: tests

## Next checks

- [x] Verify debug build, JVM unit tests, lint and UI-test APK compilation in GitHub Actions.
- [ ] Run instrumentation tests on a device or emulator.
- [ ] Verify refresh success, failed refresh and saved items after restart.
- [ ] Add real screenshots; consider pagination, accessibility and database migration tests.

MIT licensed. Personal sample, not employer code.
