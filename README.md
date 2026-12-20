# The Internet — Selenium Web Automation Final Project

## 1. Project overview
This project automates selected UI features on [The Internet](https://the-internet.herokuapp.com/) using Java, Selenium WebDriver, JUnit 5, Maven, and Eclipse.

**Team size:** 5 students  
**Test cases implemented:** 17 (minimum required: 15)

## 2. Team and responsibilities
| Student | Name | Assigned feature | Test class |
|---|---|---|---|
| 1 | Karem Wageh | Form Authentication | `FormAuthenticationTests` |
| 2 | Mohamed Medhat | Checkboxes | `CheckboxesTests` |
| 3 | Mohamed Galal | Dropdown | `DropdownTests` |
| 4 | Mohamed Hussine | JavaScript Alerts | `JavaScriptAlertsTests` |
| 5 | Morkos Omil | File Upload | `FileUploadTests` |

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

## 8. Test execution evidence
Latest full run (Eclipse JUnit 5 and Maven): **17 run, 0 failures, 0 errors, 0 skipped**. Screenshots are saved under `target/screenshots/`. Add the GitHub repository URL and PR links to the report once the repository is created.

## 9. Responsible use
Use this practice site only for normal, low-volume UI testing. Do not submit real personal information, real credentials, payment details, or run load/stress/parallel traffic tests.
