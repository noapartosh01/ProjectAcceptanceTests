# Project Acceptance Tests
Java 21 and JUnit 5. Four acceptance tests for proposing and registering final projects.

## Run
On Windows, open this folder in VS Code and run in PowerShell:

```powershell
powershell -ExecutionPolicy Bypass -File .\run-tests.ps1
```

The script downloads the pinned JUnit console jar from Maven Central on first use (internet required), compiles sources and runs tests. Alternatively, with Maven installed, run `mvn test`.

## Design
`ProjectBridge` describes business operations and test observations. `ProjectBridgeStub` supplies scripted responses, not production logic. Each test starts with a reset fixture: no new proposal, approved P205 with no registered students, two eligible third-year students with no other project, and a consenting supervisor with three projects. The last eligibility details are scenario assumptions represented by the scripted stub. `AcceptanceTest` injects the chosen interface implementation through `BridgeFactory` and resets it before and after each test.

To connect a real application, implement `ProjectBridge`, including fixture setup and cleanup, compile the adapter and its dependencies, then select it using `mvn test -Dbridge.class=acceptance.ProjectBridgeReal` (example class name; not implemented). The story tests remain unchanged. The stub only demonstrates the test infrastructure, not correctness of the real system.
