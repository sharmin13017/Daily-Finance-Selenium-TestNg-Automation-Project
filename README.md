## Project Summary
This project automates multiple end-to-end scenarios of the Daily Finance application using Selenium WebDriver and TestNG. The framework is designed using the Page Object Model (POM) pattern for better maintainability and reusability of code.
In addition, the project integrates with Rest Assured to validate and read email confirmations (e.g., registration and password reset emails). Data-driven testing has been implemented using CSV files to handle multiple test datasets.
The test suite is structured into Smoke Tests and Regression Tests for efficient execution in CI/CD pipelines.  

## Technology used:
- Language: Java
- Build System: Gradle
- Automation tool and framework: Selenium and TestNG, Rest Assured
- Data manipulation: Simple JSON and CSV Parser

  ## Peoject Description

  The automated test cases cover the following scenarios:

 - User Registration & Email Verification

 - Navigate to Daily Finance

 - Register a new user with a unique email address.

 - Validate that a confirmation email is received using Rest Assured.

2. Password Reset Workflow

- Initiate password reset by providing a registered email.

- Write and execute negative test cases (e.g., invalid email format, unregistered email).

- Request a reset link with the valid registered Gmail account.

- Retrieve the password reset email, set a new password, and confirm password reset.

- Verify login:

   - Login with new password → successful.

   - Login with old password → failed.

3. Profile Update

- Log in with the updated account.

- Upload a new profile image.

- Update the registered email address (to a new Gmail).

- Logout and attempt login:

  - Login with new email → successful.

  - Login with old email → failed.

4. Cost/Expenditure Management

- Prepare a CSV file with 5 rows of data containing:

  - Item name, amount, quantity, purchase date, month, and remarks.

- Automate cost addition from the CSV file (loop through 5 rows).

- Validate that all 5 items appear in the expense list.

- Calculate and print the total cost, and assert it matches the expected sum.

- Search for an item by name and validate that the displayed cost matches the item’s price.

5. Admin Portal Verification

- Log in as Admin (credentials passed via terminal/CLI parameters).

- Search for the user by the updated email.

- Validate that the updated email details are correctly displayed in the Admin Dashboard.

6. Test Suite Organization

- Smoke Suite → Covers critical paths: registration, login, password reset, and cost addition.

- Regression Suite → Covers full scenarios: profile update, email validation, CSV-driven cost management, and admin validations.

  ## How to run this project

- Clone the project
- Open the project from IntellIJ; File>Open>Select and expand folder>Open as project
- Hit this command: gradle clean test -PsuiteName="regressionSuite.xml" to run the regression suite or gradle clean test -PsuiteName="smokeSuite.xml" to run the smoke suite.

## Excel Test Case Report
- Click Here To See The Test Case Excel Report
  
