# Selenium Automation Framework

**Technology:** Java 21 | Selenium 4.33.0 | TestNG 7.11.0 | Maven

## Task Summary

| Task | Question | Description | TestNG Group |
|---|---|---|---|
| Task 1 | Question 1 | Login Functionality | login |
| Task 1 | Question 2 | Practice Form Automation | form |
| Task 1 | Question 3 | Dropdown Handling | dropdown |
| Task 2 | Question 1 | Amazon Product Search and Dynamic Element Identification | amazon |
| Task 2 | Question 2 | File Upload and Download | upload, download |
| Task 2 | Question 3 | JavaScript Alerts Handling | alerts |
| Task 3 | Question 1 | Shadow DOM Handling | shadow |
| Task 3 | Question 2 | Parallel Test Execution | parallel |
| Task 3 | Question 3 | Infinite Scroll Handling | scroll |

## Execution Commands

### Execute All Tests (Default)

```powershell
mvn clean test
```

### Execute Individual Questions

| Task | Question | Command |
|---|---|---|
| Task 1 | Question 1 | `mvn clean test "-Dgroups=login"` |
| Task 1 | Question 2 | `mvn clean test "-Dgroups=form"` |
| Task 1 | Question 3 | `mvn clean test "-Dgroups=dropdown"` |
| Task 2 | Question 1 | `mvn clean test "-Dgroups=amazon"` |
| Task 2 | Question 2 | `mvn clean test "-Dgroups=upload,download"` |
| Task 2 | Question 3 | `mvn clean test "-Dgroups=alerts"` |
| Task 3 | Question 1 | `mvn clean test "-Dgroups=shadow"` |
| Task 3 | Question 2 | `mvn clean test "-Dgroups=parallel"` |
| Task 3 | Question 3 | `mvn clean test "-Dgroups=scroll"` |

---

# Task 1 – Detailed Questions

## Question 1 – Login Functionality

- Open the login application.
- Enter username and password.
- Click the Login button.
- Verify login functionality.

**Command:**
```powershell
mvn clean test "-Dgroups=login"
```

## Question 2 – Practice Form Automation

- Enter user details.
- Select date of birth.
- Select gender and hobbies.
- Select state and city.
- Submit and verify the form.

**Command:**
```powershell
mvn clean test "-Dgroups=form"
```

## Question 3 – Dropdown Handling

- Identify dropdown elements.
- Select required options.
- Verify selected values.

**Command:**
```powershell
mvn clean test "-Dgroups=dropdown"
```

---

# Task 2 – Detailed Questions

## Question 1 – Amazon Product Search

**Application:** https://www.amazon.in/

- Search for a product.
- Identify the matching product dynamically.
- Click the product link.
- Handle the newly opened browser tab.
- Retrieve product title and URL.
- Verify the title contains the search text.
- Verify the product URL belongs to Amazon India.

**Command:**
```powershell
mvn clean test "-Dgroups=amazon"
```

## Question 2 – File Upload and Download

**Application:** https://demoqa.com/upload-download

**File Upload:**
- Upload a sample text file.
- Verify the uploaded file name.

**File Download:**
- Download the sample file.
- Save it in the project downloads directory.
- Verify the downloaded file exists and is not empty.

**Command:**
```powershell
mvn clean test "-Dgroups=upload,download"
```

## Question 3 – JavaScript Alerts

**Application:** https://demoqa.com/alerts

- Handle a simple alert and click OK.
- Handle a timer alert and click OK.
- Handle a confirmation alert and click Cancel.
- Handle a prompt alert, enter text and click OK.
- Verify alert messages and results.

**Command:**
```powershell
mvn clean test "-Dgroups=alerts"
```

---

# Task 3 – Detailed Questions

## Question 1 – Shadow DOM Handling

- Identify elements inside Shadow DOM.
- Access Shadow DOM elements using Selenium.
- Interact with elements inside the Shadow Root.
- Verify the expected element details.

**Command:**
```powershell
mvn clean test "-Dgroups=shadow"
```

## Question 2 – Parallel Test Execution

- Configure parallel test execution using TestNG.
- Execute multiple test methods concurrently.
- Verify independent browser sessions.
- Validate test execution results.

**Command:**
```powershell
mvn clean test "-Dgroups=parallel"
```

## Question 3 – Infinite Scroll Handling

**Application:** https://the-internet.herokuapp.com/infinite_scroll

- Scroll the page using Selenium Actions.
- Use JavaScript to scroll the page.
- Validate dynamically loaded content.
- Load 10 additional paragraphs.
- Retrieve and print the text of the 10 newly loaded paragraphs.

**Command:**
```powershell
mvn clean test "-Dgroups=scroll"
```

---

## Default Maven Configuration

The following TestNG groups are configured by default in `pom.xml`:

```xml
<groups>login,form,dropdown,amazon,upload,download,alerts,shadow,parallel,scroll</groups>
```

Running the following command executes all configured test groups:

```powershell
mvn clean test
```