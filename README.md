# The Internet — Selenium Web Automation Final Project

## 1. Project overview
This project automates selected UI features on [The Internet](https://the-internet.herokuapp.com/) using Java, Selenium WebDriver, JUnit 5, Maven, and Eclipse.

**Team size:** 5 students  
**Test cases implemented:** 17 (minimum required: 15)

## 2. Team and Responsibilities

The project was completed by a team of five students.

| Student | Name | GitHub Account | Assigned Feature | Branch |
|---|---|---|---|---|
| 1 | Karem Wageh | To be added | Form Authentication | `feature/form-authentication` |
| 2 | Mohamed Medhat | [CodeEdoo](https://github.com/CodeEdoo) | Checkboxes | `feature/mohamed-medhat-checkboxes` |
| 3 | Mohamed Galal | [mohamedgalalf38-source](https://github.com/mohamedgalalf38-source) | Dropdown | `feature/dropdown` |
| 4 | Mohamed Hussine | [mh379269-cloud](https://github.com/mh379269-cloud) | JavaScript Alerts | `feature/javascript-alerts` |
| 5 | Morkos Omil | [morkos2005-lgtm](https://github.com/morkos2005-lgtm) | File Upload | `feature/file-upload` |

All five features were integrated into the `main` branch through Pull Requests.

## 3. Requirements
- Java JDK 17 or later
- Maven 3.8+
- Eclipse IDE (or another Java IDE)
- Google Chrome installed
- Internet connection to access the practice website

Selenium Manager (included with Selenium 4) attempts to resolve the matching ChromeDriver automatically. If your environment blocks this, configure ChromeDriver separately.

## 4. Run the tests
1. Clone the repository.
2. Open the folder containing `pom.xml` as an existing Maven project in Eclipse.
3. Wait for Maven dependencies to download.
4. Run all tests with:

```bash
mvn clean test
```

Run in headless mode:

```bash
mvn clean test -Dheadless=true
```

Run one test class:

```bash
mvn -Dtest=FormAuthenticationTests test
```

JUnit/Surefire reports are written under `target/surefire-reports/`. A screenshot is saved after each test under `target/screenshots/` when the browser session is available.

## 5. Project structure
```text
src/test/java/com/team/theinternet/
├── base/
│   └── BaseTest.java
└── tests/
    ├── FormAuthenticationTests.java
    ├── CheckboxesTests.java
    ├── DropdownTests.java
    ├── JavaScriptAlertsTests.java
    └── FileUploadTests.java
src/test/resources/uploads/
├── sample.txt
├── empty.txt
└── sample file with spaces.txt
```

## 6. Test design: EP and BVA
- **Equivalence Partitioning (EP):** group inputs or UI states expected to behave similarly, then test representative values.
- **Boundary Value Analysis (BVA):** test values at and around documented minimum/maximum limits.
- Do not invent validation limits. Where the selected page does not expose a meaningful numeric or length boundary, record BVA as **Not Applicable** and explain why.
- The dropdown and checkbox pages do not expose a numeric input boundary. The file-upload page does not document a file-size or extension restriction, so this project does not invent one.

See `docs/test-plan.md` and `docs/Final_Project_Report.pdf` for the test inventory and analysis.

## 7. GitHub collaboration workflow
Each member should work on their own feature branch, not directly on `main`:

```bash
git switch main
git pull origin main
git switch -c feature/karem-wageh-form-auth
# make changes
git add .
git commit -m "Add form authentication tests"
git push -u origin feature/karem-wageh-form-auth
```

Suggested branches:
- `feature/karem-wageh-form-auth`
- `feature/mohamed-medhat-checkboxes`
- `feature/mohamed-galal-dropdown`
- `feature/mohamed-hussine-js-alerts`
- `feature/morkos-omil-file-upload`

Open a Pull Request from each feature branch into `main`. A teammate reviews it; resolve conflicts and merge. After all five PRs are merged, pull the updated `main` and run `mvn clean test` on the integrated project.

**Important:** Add the real GitHub repository URL, PR links, commit evidence, and screenshots to the report after your team creates the repository. These are intentionally left as placeholders rather than fabricated.

## 8. Test Execution Evidence

The complete test suite was successfully executed using Eclipse JUnit 5 and Maven.

### Final Test Results

| Metric | Result |
|---|---:|
| Tests Run | 17 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Success Rate | 100% |
| Build Status | BUILD SUCCESS |

All 17 automated Selenium tests passed successfully.

### Screenshots

Test execution screenshots are saved under:

`target/screenshots/`

### GitHub Repository

Repository: https://github.com/CodeEdoo/Selenium_Final_Project

### Pull Requests

All five feature branches were successfully merged into the `main` branch.

[View all Pull Requests](https://github.com/CodeEdoo/Selenium_Final_Project/pulls?q=is%3Apr+is%3Aclosed)
## 9. Responsible use
Use this practice site only for normal, low-volume UI testing. Do not submit real personal information, real credentials, payment details, or run load/stress/parallel traffic tests.
