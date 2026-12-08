# Automation Exercise - Selenium & TestNG Test Automation

End-to-end UI test automation suite for [Automation Exercise](https://automationexercise.com/) built with **Java**, **Selenium WebDriver**, **TestNG**, and **Maven** using the **Page Object Model (POM)** design pattern.

---

## Tech Stack & Dependencies

- **Language:** Java (configured for Java 8 in Eclipse `.classpath`)
- **Build Tool:** Maven (`pom.xml`)
- **Browser Automation:** Selenium Java `4.31.0`
- **Test Framework:** TestNG `7.11.0`
- **Browser:** Google Chrome (`ChromeDriver`)
- **Design Pattern:** Page Object Model (POM) with `PageFactory`

---

## Project Structure

```text
Automation_Exercise_Automation_Project/
├── images/
│   └── messi.jpg                          # Sample image used in Contact Us file upload test
├── src/
│   ├── main/java/pages/
│   │   ├── PageBase.java                  # Base Page class initializing PageFactory elements
│   │   ├── HomePage.java                  # Home page navigation links
│   │   ├── LoginPage.java                 # Login & logout elements and actions
│   │   ├── RegisterPage.java              # User registration, account info, and deletion
│   │   ├── ProductPage.java               # Product listing, details, search, categories, reviews
│   │   ├── CartPage.java                  # Cart management, checkout, and payment form
│   │   └── ContactUsPageWithRobotWay.java # Contact Us form with Robot-based file upload
│   └── test/java/
│       ├── Cart_Suite.xml                 # TestNG suite for Cart tests
│       ├── contactUsSuite.xml             # TestNG suite for Contact Us tests
│       ├── Login_Suite.xml                # TestNG suite for Login tests
│       ├── Register_Suite.xml             # TestNG suite for Registration tests
│       └── tests/
│           ├── TestBase.java              # Base test class (ChromeDriver setup & teardown)
│           ├── Regoster_PositiveScenairo.java
│           ├── Register_NegativeScenario.java
│           ├── Login_happyScenario.java
│           ├── Login_negativeScenario.java
│           ├── ContactUs_happyScenario.java
│           ├── ProductTest.java
│           ├── cartTestLogin.java
│           └── cartTestRegister.java
└── pom.xml
```

---

## Automated Test Scenarios

### 1. User Registration
- **Positive Registration & Account Deletion** (`Regoster_PositiveScenairo.java`):
  - Navigates to Signup/Login, registers a new user, fills mandatory and optional account details, verifies `ACCOUNT CREATED!`, confirms logged-in state, deletes the account, and verifies `ACCOUNT DELETED!`.
- **Negative Registration** (`Register_NegativeScenario.java`):
  - Attempts to register with an already-existing email address and verifies the `"Email Address already exist!"` error message.

### 2. User Login & Logout
- **Happy Scenario** (`Login_happyScenario.java`):
  - Logs in with valid credentials, verifies the `"Logged in as"` header link, and logs out.
- **Negative Scenario** (`Login_negativeScenario.java`):
  - Attempts to log in with invalid credentials and verifies the `"Your email or password is incorrect!"` error message.

### 3. Products (`ProductTest.java`)
- **View All Products & Product Details (`TPD`)**: Verifies the All Products page and checks product details (name, category, price, availability, condition, brand).
- **Search Product (`TPS`)**: Searches for `"Blue Top"` and verifies matching search results.
- **Add Product Review (`TPR`)**: Opens a product's details page, submits a review, and verifies the confirmation message.
- **Browse Categories (`TPC`)**: Navigates through `Women > Dress` and `Men > Jeans` categories and verifies category headings.

### 4. Cart & Checkout
- **Cart & Checkout with Existing Account (`cartTestLogin.java`)**:
  - Verifies empty cart navigation, adds a product to the cart, inspects product details, removes the item from the cart, then adds a product again, logs in during checkout, enters payment details, and verifies `"Congratulations! Your order has been confirmed!"`.
- **Cart & Checkout with New Registration (`cartTestRegister.java`)**:
  - Verifies empty cart navigation, adds and removes a product, then adds a product, registers a new account during checkout, enters payment details, and verifies `"Congratulations! Your order has been confirmed!"`.

### 5. Contact Us (`ContactUs_happyScenario.java`)
- Fills out the Contact Us form, uploads `images/messi.jpg` using `java.awt.Robot` and the system clipboard, accepts the confirmation alert, and verifies `"Success! Your details have been submitted successfully."`.

---

## Prerequisites

- **Java JDK 8** or higher
- **Maven** installed and configured on `PATH`
- **Google Chrome** browser installed
- **Windows OS** (recommended for `ContactUs_happyScenario`, as `ContactUsPageWithRobotWay.java` uses Windows path separators `\\images\\messi.jpg` and `Ctrl+V` via `java.awt.Robot`)

---

## How to Run

1. **Clone the repository:**
   ```bash
   git clone <your-repository-url>
   cd Automation_Exercise_Automation_Project
   ```

2. **Install dependencies:**
   ```bash
   mvn clean test-compile
   ```

3. **Run tests via Maven:**
   ```bash
   mvn test
   ```

4. **Run individual TestNG suites** (from your IDE or Maven Surefire):
   - `src/test/java/Login_Suite.xml`
   - `src/test/java/Register_Suite.xml`
   - `src/test/java/contactUsSuite.xml`
   - `src/test/java/Cart_Suite.xml` *(Note: currently references `tests.cartTest`; update it to `tests.cartTestLogin` / `tests.cartTestRegister` before running)*

---

## Test Data Note

The test classes use **placeholder/dummy data** (e.g., `valid.user@example.com`, `DummyPass@123`). Before running the suite, replace these values with your own test account credentials on [Automation Exercise](https://automationexercise.com/):
- `Login_happyScenario` and `cartTestLogin` require an existing registered account.
- `Register_NegativeScenario` requires an email that is already registered.
- `cartTestRegister` requires an email that has not been registered yet.
