# 🚀 Swag Labs Automation Framework

Welcome to the **Swag Labs Automation Framework**! This is a robust, highly scalable, and enterprise-grade UI automation project built to ensure top-notch quality assurance. 

---

## ▶️ 1. Execution Steps

**How to run these project ?**  
**Answer - `mvn clean test`**

1. Open your terminal or command prompt.
2. Navigate to the project root directory (`Swag_Labs_Automation`).
3. Run the following Maven command to execute the entire suite:
```sh
mvn clean test
```
*This will automatically compile the code, download dependencies, and execute all tests smoothly in visible mode.*

**How to run only a single scenario?**
If you want to run a specific scenario independently, use the commands below:

- **Scenario 1 (Login Validation):**
  ```sh
  mvn clean test -Dtest=LoginTest
  ```
- **Scenario 2 (Product Purchase Flow):**
  ```sh
  mvn clean test -Dtest=CheckoutTest
  ```
- **Scenario 3 (Sorting Validation):**
  ```sh
  mvn clean test -Dtest=SortingTest
  ```
- **Scenario 4 (Responsive Validation):**
  ```sh
  mvn clean test -Dtest=ResponsiveTest
  ```

### Where reports are generated:
Once the execution finishes, open this file in any web browser:
👉 `reports/ExtentReport.html`

### Where screenshots are generated:
If any tests fail, screenshots are saved here:
👉 `screenshots/` directory (and automatically embedded into the Extent Report).

---

## 📖 2. Project Overview

**What is this framework?**
This framework is an automated testing solution built using Java and Playwright. It systematically tests the functionality of the Swag Labs e-commerce website (https://www.saucedemo.com/).

**Why was this framework created?**
It was created to replace manual, repetitive testing with a fast, reliable, and automated approach.

**What business flow does it automate?**
It automates critical e-commerce flows including user authentication, product sorting, cart management, checkout processes, and responsive design validations.

**Benefits of automation:**
- Eliminates human error during repetitive testing tasks.
- drastically reduces the time required for regression testing.
- Provides immediate feedback on application health.
- Boosts overall software quality and deployment confidence.

---

## ✨ 3. Key Features

- **Page Object Model (POM):** Keeps test logic and UI elements strictly separated.
- **Reusable Methods:** Prevents code duplication and ensures faster test creation.
- **Dynamic Test Data:** Automatically generates random, constraint-compliant test data to mimic real varied user input during transactions.
- **Dynamic Waits:** Professional synchronization without hardcoded delays for stable, flaky-free execution.
- **Screenshot on Failure:** Automatically captures visual evidence when a test breaks.
- **Extent Reports:** Generates rich, interactive HTML reports for deep execution insights.
- **Modular Framework:** Components are decoupled, meaning changes in one area won't break others.
- **Scalable Structure:** Built from the ground up to easily accommodate hundreds of future test cases.
- **Easy Maintenance:** Clean code practices ensure that anyone can pick up and maintain the project.
- **Cross-Browser Support Possibility:** Easily configurable to run tests on Chromium, Firefox, or WebKit.
- **Faster Execution:** Optimized Playwright bindings provide ultra-fast browser interactions.
- **Clean Architecture:** Strictly follows professional Java coding standards.

---

## 📂 4. Complete Project Structure

Here is a clear breakdown of every folder and file in the framework:

* **`src/main/java`** 
  * *Why:* Stores all the core framework logic and page objects.
  * *Benefit:* Keeps the test code isolated from the structural framework logic.
* **`src/main/java/pages`**
  * *Contains:* `LoginPage.java`, `InventoryPage.java`, `CartPage.java`, `CheckoutPage.java`.
  * *Why:* Houses the Page Object classes containing Web Elements and specific page actions.
* **`src/main/java/utils`**
  * *Contains:* `ConfigReader`, `ExtentReportManager`, `ScreenshotUtil`, `TestListener`, `DataUtil`.
  * *Why:* Stores utility helpers used globally across the framework.
* **`src/main/java/base`**
  * *Contains:* `BaseTest.java`.
  * *Why:* Handles the initialization (setup) and teardown of Playwright browsers before and after tests.
* **`src/test/java/tests`**
  * *Contains:* All actual test scenarios (`LoginTest`, `CheckoutTest`, etc.).
  * *Why:* Where all `@Test` annotations live.
  * *Benefit:* Separates test execution logic from page element locators.
* **`reports/`**
  * *Contains:* The generated `ExtentReport.html`.
  * *Why:* Automatically created to store the interactive HTML test execution reports.
* **`screenshots/`**
  * *Contains:* `.png` images of the screen.
  * *Why:* Automatically populated only when a test fails, to provide debugging evidence.
* **`src/main/resources/config.properties`**
  * *Contains:* Global configuration variables (URL, browser, credentials).
  * *Why:* Allows environment changes without touching the Java code.
* **`pom.xml`**
  * *Contains:* Maven project configuration and dependencies.
  * *Why:* Automatically downloads Playwright, TestNG, and Extent Reports libraries.
* **`testng.xml`**
  * *Contains:* The TestNG suite configuration.
  * *Why:* Defines the execution order, groups tests, and attaches listeners for reporting.

---

## 🏗️ 5. Page Object Model (POM) Architecture Clearly Explained

This framework strictly follows the **Page Object Model**. 

- **Single Source of Truth:** If a web locator (like a button ID) changes in the future, there is no need to update it across 50 different test files. 
- **Only One File to Modify:** You simply update the locator in the specific Page class (e.g., `LoginPage.java`), and all tests using it are instantly fixed.
- **Improves Maintainability:** The codebase remains incredibly clean and easy to read.
- **Reduces Duplicate Code:** Elements are defined exactly once.
- **Makes Framework Scalable:** New pages can be added seamlessly as the application grows.

---

## 🧪 6. All Automation Scenarios Explained

### Scenario 1: Login Validation
*Validates the authentication gateway.*
- **Valid login:** Ensures proper credentials grant access to the inventory.
- **Invalid login:** Ensures wrong passwords throw the correct error.
- **Locked user validation:** Ensures blocked accounts are properly denied access.

### Scenario 2: Product Purchase Flow
*Validates the core business transaction.*
- **Login:** Authenticates the user.
- **Add product:** Ensures items can be added to the cart.
- **Remove product:** Validates cart manipulation.
- **Checkout:** Steps through the entire payment/shipping flow.
- **Order confirmation validation:** Confirms the final success message appears ("Thank you for your order!").

### Scenario 3: Sorting Validation
*Validates data organization logic.*
- **Name sorting:** Ensures products sort correctly alphabetically (A-Z and Z-A).
- **Price sorting:** Ensures items sort properly from low to high.

### Scenario 4: Responsive Validation
*Validates full end-to-end UI stability across devices.*
- **Desktop Viewport (1920x1080):** Executes the full checkout flow on standard desktop resolution.
- **Tablet Viewport (768x1024):** Executes the full checkout flow on tablet dimensions.
- **Mobile Viewport (375x812):** Executes the full checkout flow on mobile dimensions.
*Note: Each viewport executes the entire business flow (Login -> Add to Cart -> Checkout -> Order Validation -> Logout) to guarantee UI stability across all major device types.*

---

## 🛠️ 7. Reusable Methods

- **Common methods are reused across the framework:** Utilities for reading configs, taking screenshots, generating random test data (`DataUtil`), and handling browsers are centralized.
- **Dynamic Data Generation:** Checkout details are generated dynamically per test to thoroughly exercise input validation with varied, fresh data.
- **Reduces duplicate code:** Actions like `login()` are written once in the Page Object and called by multiple tests.
- **Makes test creation easier:** New tests simply combine existing reusable methods like building blocks.
- **Faster future enhancement:** Updating a reusable method instantly updates the behavior across the entire framework.

---

## ⏳ 8. Dynamic Waits (Professional Synchronization)

- **No `Thread.sleep()` used:** Hardcoded waits slow down tests and cause random flakiness. They are strictly avoided.
- **Professional Playwright waits implemented:** We use robust methods like `waitForLoadState(LoadState.NETWORKIDLE)` and `waitForSelector()`.
- **Improves stability:** The framework dynamically waits exactly as long as needed for an element to appear—no more, no less.
- **Reduces flaky tests:** Eliminates failures caused by slow internet or server lag.
- **Makes execution smoother:** Actions execute exactly when the page is ready, mimicking a human user flawlessly.

---

## 📊 9. Reporting System (Extent Reports)

- **Extent Reports generated after execution:** A beautiful HTML report is created instantly after the test run.
- **Easy to identify passed/failed test cases:** Features clear, color-coded graphs (Green for Pass, Red for Fail).
- **Useful for debugging and client reporting:** The interactive report can be easily shared with stakeholders, managers, or clients to prove application quality.

---

## 📸 10. Screenshot on Failure

- **Captured automatically:** If any test fails, Playwright instantly captures a full-page screenshot of the exact moment of failure.
- **Helps debugging:** Engineers don't have to guess what went wrong; they can just look at the picture.
- **Failure evidence available:** Screenshots are automatically attached directly inside the Extent HTML report.

---

## 🛡️ 11. Failure Handling Professionally

- **Framework does NOT stop execution:** Even if one scenario fails (e.g., Login fails), the framework gracefully handles it and moves on.
- **Remaining scenarios continue execution:** The rest of the suite will continue to run to completion.
- **Failure screenshots captured automatically:** Evidence is secured immediately.
- **Reports updated properly:** The final report will show exactly which test failed and which passed.
- **Identify all failures in a single execution:** You get a full diagnostic of the entire application in one run, rather than fixing one error at a time.

---

## 🧩 12. Why Separate Classes Were Created

- **Each scenario has a separate test class:** (e.g., `LoginTest`, `CheckoutTest`).
- **Better organization:** The project reads like a clean, well-organized book.
- **Easier maintenance:** When the checkout flow breaks, you know exactly which file to look at.
- **Easier debugging:** Isolates test failures to specific components.
- **Easier future enhancement:** Multiple engineers can work on different classes simultaneously without merge conflicts.

---

## 📈 13. Scalability

- **New test cases can be added easily:** Just create a new test file, call the page objects, and run.
- **Framework supports future expansion:** Capable of handling API testing or Database validations in the future if needed.
- **Easy to maintain for large projects:** The folder structure will not become chaotic even if 1,000+ tests are added.

---

## 🏢 14. Benefits for Real Projects

- **Suitable for enterprise applications:** Built with the exact architecture used by top tech companies.
- **Maintainable for long-term usage:** Code standards ensure the project won't become legacy spaghetti code.
- **Team collaboration friendly:** Maven and POM make it incredibly easy for multiple QA engineers to contribute.
- **Reduces manual testing effort:** Frees up QA teams to perform exploratory testing while automation handles the regression.

---

## 🎯 15. Professional Conclusion

This framework strictly adheres to **industry-standard best practices** for Software Quality Engineering. It was meticulously built with **maintainability, scalability, and robust execution** in mind. By avoiding bad practices like static waits and hardcoded logic, and instead leveraging powerful tools like Playwright and Page Object Model, this framework is entirely suitable and ready for any real-world, enterprise-level automation project. 

Happy Testing! 🚀
