# Detailed Test Cases — The Internet Selenium Project

**Common preconditions:** Java 17+, Maven, Chrome, internet access, project dependencies resolved. Each test starts with a fresh browser.

**Execution note:** Suite executed in Eclipse (JUnit 5): 17/17 passed, 0 errors, 0 failures.

## TC-LOGIN-01 — Form Authentication
- **Owner:** Karem Wageh
- **Preconditions:** Website reachable; Chrome and project dependencies available.
- **Steps:** Open /login; enter valid username and password; click Login.
- **Test data:** tomsmith / SuperSecretPassword!
- **EP class:** Positive; valid credentials
- **BVA:** N/A — no published length limit
- **Expected result:** Secure Area opens; success flash message is visible.
- **Actual result:** Passed (full suite: 17/17, 0 failures, 0 errors)
- **Status:** Passed

## TC-LOGIN-02 — Form Authentication
- **Owner:** Karem Wageh
- **Preconditions:** Website reachable; Chrome and project dependencies available.
- **Steps:** Open /login; enter invalid username and valid password; click Login.
- **Test data:** wrong-user / SuperSecretPassword!
- **EP class:** Negative; invalid username
- **BVA:** N/A — no published length limit
- **Expected result:** Login page remains; invalid-username message appears.
- **Actual result:** Passed (full suite: 17/17, 0 failures, 0 errors)
- **Status:** Passed

## TC-LOGIN-03 — Form Authentication
- **Owner:** Karem Wageh
- **Preconditions:** Website reachable; Chrome and project dependencies available.
- **Steps:** Open /login; enter valid username and invalid password; click Login.
- **Test data:** tomsmith / wrong-password
- **EP class:** Negative; invalid password
- **BVA:** N/A — no published length limit
- **Expected result:** Login page remains; invalid-password message appears.
- **Actual result:** Passed (full suite: 17/17, 0 failures, 0 errors)
- **Status:** Passed

## TC-LOGIN-04 — Form Authentication
- **Owner:** Karem Wageh
- **Preconditions:** Website reachable; Chrome and project dependencies available.
- **Steps:** Open /login; leave both fields empty; click Login.
- **Test data:** Username: empty; Password: empty
- **EP class:** Negative; empty-input class
- **BVA:** N/A — no published length limit
- **Expected result:** Login is rejected; invalid-username message appears.
- **Actual result:** Passed (full suite: 17/17, 0 failures, 0 errors)
- **Status:** Passed

## TC-CHECK-01 — Checkboxes
- **Owner:** Mohamed Medhat
- **Preconditions:** Website reachable; Chrome and project dependencies available.
- **Steps:** Open /checkboxes; inspect both checkbox states.
- **Test data:** Checkbox 1 and Checkbox 2
- **EP class:** EP: unchecked and checked state classes
- **BVA:** N/A — binary state, no numeric limit
- **Expected result:** Two checkboxes exist; first is unchecked and second is checked.
- **Actual result:** Passed (full suite: 17/17, 0 failures, 0 errors)
- **Status:** Passed

## TC-CHECK-02 — Checkboxes
- **Owner:** Mohamed Medhat
- **Preconditions:** Website reachable; Chrome and project dependencies available.
- **Steps:** Open /checkboxes; click Checkbox 1 if unchecked; inspect state.
- **Test data:** Checkbox 1
- **EP class:** Positive; unchecked → checked
- **BVA:** N/A — binary state, no numeric limit
- **Expected result:** Checkbox 1 is selected.
- **Actual result:** Passed (full suite: 17/17, 0 failures, 0 errors)
- **Status:** Passed

## TC-CHECK-03 — Checkboxes
- **Owner:** Mohamed Medhat
- **Preconditions:** Website reachable; Chrome and project dependencies available.
- **Steps:** Open /checkboxes; click Checkbox 2 if checked; inspect state.
- **Test data:** Checkbox 2
- **EP class:** Positive; checked → unchecked
- **BVA:** N/A — binary state, no numeric limit
- **Expected result:** Checkbox 2 is not selected.
- **Actual result:** Passed (full suite: 17/17, 0 failures, 0 errors)
- **Status:** Passed

## TC-DROP-01 — Dropdown
- **Owner:** Mohamed Galal
- **Preconditions:** Website reachable; Chrome and project dependencies available.
- **Steps:** Open /dropdown; inspect selected option.
- **Test data:** Default placeholder
- **EP class:** EP: default/empty selection
- **BVA:** N/A — finite list, no numeric boundary
- **Expected result:** “Please select an option” is selected initially.
- **Actual result:** Passed (full suite: 17/17, 0 failures, 0 errors)
- **Status:** Passed

## TC-DROP-02 — Dropdown
- **Owner:** Mohamed Galal
- **Preconditions:** Website reachable; Chrome and project dependencies available.
- **Steps:** Open /dropdown; select Option 1; inspect selected value.
- **Test data:** Option 1 (value 1)
- **EP class:** EP: valid option class
- **BVA:** N/A — finite list, no numeric boundary
- **Expected result:** Option 1 is selected and its value is 1.
- **Actual result:** Passed (full suite: 17/17, 0 failures, 0 errors)
- **Status:** Passed

## TC-DROP-03 — Dropdown
- **Owner:** Mohamed Galal
- **Preconditions:** Website reachable; Chrome and project dependencies available.
- **Steps:** Open /dropdown; select Option 2; inspect selected value.
- **Test data:** Option 2 (value 2)
- **EP class:** EP: valid option class
- **BVA:** N/A — finite list, no numeric boundary
- **Expected result:** Option 2 is selected and its value is 2.
- **Actual result:** Passed (full suite: 17/17, 0 failures, 0 errors)
- **Status:** Passed

## TC-ALERT-01 — JavaScript Alerts
- **Owner:** Mohamed Hussine
- **Preconditions:** Website reachable; Chrome and project dependencies available.
- **Steps:** Open /javascript_alerts; click JS Alert; read and accept alert.
- **Test data:** Alert text expected: I am a JS Alert
- **EP class:** Positive; alert accepted
- **BVA:** N/A — no input range
- **Expected result:** Result says “You successfully clicked an alert”.
- **Actual result:** Passed (full suite: 17/17, 0 failures, 0 errors)
- **Status:** Passed

## TC-ALERT-02 — JavaScript Alerts
- **Owner:** Mohamed Hussine
- **Preconditions:** Website reachable; Chrome and project dependencies available.
- **Steps:** Click JS Confirm; accept confirmation.
- **Test data:** Confirm dialog
- **EP class:** Positive; accepted path
- **BVA:** N/A — no input range
- **Expected result:** Result says “You clicked: Ok”.
- **Actual result:** Passed (full suite: 17/17, 0 failures, 0 errors)
- **Status:** Passed

## TC-ALERT-03 — JavaScript Alerts
- **Owner:** Mohamed Hussine
- **Preconditions:** Website reachable; Chrome and project dependencies available.
- **Steps:** Click JS Confirm; dismiss confirmation.
- **Test data:** Confirm dialog
- **EP class:** Negative/cancel path
- **BVA:** N/A — no input range
- **Expected result:** Result says “You clicked: Cancel”.
- **Actual result:** Passed (full suite: 17/17, 0 failures, 0 errors)
- **Status:** Passed

## TC-ALERT-04 — JavaScript Alerts
- **Owner:** Mohamed Hussine
- **Preconditions:** Website reachable; Chrome and project dependencies available.
- **Steps:** Click JS Prompt; enter text; accept prompt.
- **Test data:** Selenium test input
- **EP class:** Positive; prompt text supplied
- **BVA:** N/A — no published prompt length limit
- **Expected result:** Result says “You entered: Selenium test input”.
- **Actual result:** Passed (full suite: 17/17, 0 failures, 0 errors)
- **Status:** Passed

## TC-UPLOAD-01 — File Upload
- **Owner:** Morkos Omil
- **Preconditions:** Website reachable; Chrome and project dependencies available.
- **Steps:** Open /upload; select sample.txt; click Upload.
- **Test data:** sample.txt
- **EP class:** Positive; ordinary text file
- **BVA:** N/A — no published file-size/type boundary
- **Expected result:** Uploaded filename is displayed as sample.txt.
- **Actual result:** Passed (full suite: 17/17, 0 failures, 0 errors)
- **Status:** Passed

## TC-UPLOAD-02 — File Upload
- **Owner:** Morkos Omil
- **Preconditions:** Website reachable; Chrome and project dependencies available.
- **Steps:** Open /upload; select empty.txt; click Upload.
- **Test data:** empty.txt (0 bytes)
- **EP class:** Positive; empty-file variation
- **BVA:** N/A — page publishes no minimum size
- **Expected result:** Uploaded filename is displayed as empty.txt.
- **Actual result:** Passed (full suite: 17/17, 0 failures, 0 errors)
- **Status:** Passed

## TC-UPLOAD-03 — File Upload
- **Owner:** Morkos Omil
- **Preconditions:** Website reachable; Chrome and project dependencies available.
- **Steps:** Open /upload; select file with spaces in name; click Upload.
- **Test data:** sample file with spaces.txt
- **EP class:** Positive; filename variation
- **BVA:** N/A — page publishes no filename boundary
- **Expected result:** Uploaded filename is displayed exactly.
- **Actual result:** Passed (full suite: 17/17, 0 failures, 0 errors)
- **Status:** Passed
