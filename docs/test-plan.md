# Test Plan — The Internet

## Scope
Automate five independent features on The Internet: Form Authentication, Checkboxes, Dropdown, JavaScript Alerts, and File Upload.

## Test environment
- Website: https://the-internet.herokuapp.com/
- Language: Java 17
- Automation: Selenium WebDriver 4.27.0
- Test framework: JUnit 5.11.4
- Build: Maven
- IDE: Eclipse
- Browser: Google Chrome

## Test case inventory
| ID | Owner | Scenario | Type / EP class | BVA |
|---|---|---|---|---|
| TC-LOGIN-01 | Karem Wageh | Login with valid credentials | Positive; valid credential class | N/A: no published length boundary used |
| TC-LOGIN-02 | Karem Wageh | Invalid username | Negative; invalid username class | N/A |
| TC-LOGIN-03 | Karem Wageh | Invalid password | Negative; invalid password class | N/A |
| TC-LOGIN-04 | Karem Wageh | Empty credentials | Negative; empty-input class | N/A |
| TC-CHECK-01 | Mohamed Medhat | Verify initial checkbox states | Positive; checked/unchecked state classes | N/A: binary state, no numeric limit |
| TC-CHECK-02 | Mohamed Medhat | Check first checkbox | Positive; unchecked → checked | N/A |
| TC-CHECK-03 | Mohamed Medhat | Uncheck second checkbox | Positive; checked → unchecked | N/A |
| TC-DROP-01 | Mohamed Galal | Verify placeholder selection | Default/empty selection class | N/A: finite options, no numeric boundary |
| TC-DROP-02 | Mohamed Galal | Select Option 1 | Valid option class | N/A |
| TC-DROP-03 | Mohamed Galal | Select Option 2 | Valid option class | N/A |
| TC-ALERT-01 | Mohamed Hussine | Accept JS Alert | Positive; alert accepted | N/A: no input range |
| TC-ALERT-02 | Mohamed Hussine | Accept JS Confirm | Positive; confirmation accepted | N/A |
| TC-ALERT-03 | Mohamed Hussine | Dismiss JS Confirm | Negative/cancel path; confirmation dismissed | N/A |
| TC-ALERT-04 | Mohamed Hussine | Enter text in JS Prompt | Positive; text supplied and accepted | N/A: no published prompt length limit |
| TC-UPLOAD-01 | Morkos Omil | Upload a standard text file | Positive; selected file | N/A: no published size/type limit |
| TC-UPLOAD-02 | Morkos Omil | Upload an empty text file | Positive; zero-byte file behavior | N/A: page publishes no minimum size |
| TC-UPLOAD-03 | Morkos Omil | Upload filename containing spaces | Positive; filename variation | N/A: page publishes no filename boundary |

## EP and BVA notes
1. **Form Authentication:** valid username/password, invalid username, invalid password, and empty fields are separate representative classes. The page provides known demo credentials but does not publish minimum/maximum character lengths. Therefore BVA is not applicable to the selected data.
2. **Checkboxes:** the relevant classes are checked and unchecked. The page contains two checkboxes; there is no numeric input boundary to analyze.
3. **Dropdown:** the page provides a placeholder and two selectable options. The tests represent the default class and each valid option. The widget does not expose a numeric boundary. The standard UI does not provide a meaningful invalid option to select.
4. **JavaScript Alerts:** the tests cover alert acceptance, confirmation acceptance/cancellation, and prompt text entry. No numeric input constraints are published.
5. **File Upload:** the page instructs the user to choose a file and upload it, but does not publish extension or size limits. Tests vary file size/content and filename form without claiming unsupported validation rules. BVA is not applicable because no documented minimum/maximum exists.

## Execution and reporting
Each test creates a fresh Chrome browser in `@BeforeEach` and closes it in `@AfterEach`. Explicit waits and assertions are used. No fixed `Thread.sleep()` calls are used. Run `mvn clean test`; record the actual result and attach the generated JUnit screenshots/reports. Execution result: **17/17 passed, 0 failed, 0 skipped**.
