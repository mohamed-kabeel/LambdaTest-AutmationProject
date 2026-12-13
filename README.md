
# 🛒 E-commerce Playground - Automation Testing Project

🔧 Automated end-to-end testing for [ecommerce-playground.lambdatest.io](https://ecommerce-playground.lambdatest.io)  
👨‍💻 Developed by: Mohamed Kabeel

---

## ✅ What Was Done

- Built a complete automation framework using **Java, Selenium, TestNG, and Maven**
- Covered main E-commerce Tests:  
  - Sign Up  
  - Login  
  - Search  
  - ShoppingCart 
  - Checkout 
  - Blogs
  - WishList
  - Password
  - Address

- Designed test cases manually based on exploratory testing  
- Converted all scenarios to automated tests  
- Used `Faker` and `JSON files` for dynamic and reusable test data  
- Reported bugs found during manual and automation testing

---

## 🧰 Tools & Technologies

| Tool            | Purpose                             |
|-----------------|-------------------------------------|
| Selenium        | Browser automation                  |
| TestNG          | Test management and execution       |
| Maven           | Build and dependency management     |
| Log4j           | Logging test activities             |
| Allure Reports  | Test reports with steps & screenshots |
| Jenkins         | CI - Runs tests and publishes reports |
| GitHub          | Source code management              |
| SauceLabs       | Cloud-based cross-browser testing   |

---

## 🧱 Framework Structure

- Design pattern: **Page Object Model** with fluent (chainable) pages
- `BaseTest` owns the browser life-cycle, so test classes contain only tests
- One `config.properties`, every key overridable from the command line
- Thread-safe `DriverManager` (ThreadLocal), so suites can run in parallel

```
src/main/java/
├── config/      ConfigReader (config.properties + -D overrides)
├── driver/      BrowserFactory (chrome/firefox/edge, local or Grid) + DriverManager (ThreadLocal)
├── pages/       BasePage → AccountBase → XxxPage  (locators + actions)
└── utilities/   ElementActions, WaitUtils, TestDataReader, Log, Screenshot/Video, ExtentManager
src/test/java/
├── base/        BaseTest (driver, base URL, video, listeners)
├── flows/       Reusable steps used by many classes (LoginFlow)
├── listener/    Suite / method / test listeners (screenshot on failure)
└── tests/       <Feature>Tests classes
src/test/resources/testdata/   JSON test data
src/testRunner/                sequential.xml, parallel.xml, smoke.xml
```

➡️ **How to add a new page or test: see [CONTRIBUTING.md](CONTRIBUTING.md).**

---

## ▶️ Running the tests

| Command | What it runs |
|---------|--------------|
| `mvn test` | Full suite, sequential (`src/testRunner/sequential.xml`) |
| `mvn test -Pparallel` | Full suite, classes in parallel |
| `mvn test -Psmoke` | Login + end-to-end checkout |
| `mvn test -Dtest=LoginTests` | One class |
| `mvn test -Dbrowser=chrome -Dheadless=true` | Any config key from the command line |
| `mvn allure:serve` | Open the Allure report |

Settings live in `src/main/resources/config.properties`:

| Key | Default | Meaning |
|-----|---------|---------|
| `baseUrl` | `https://ecommerce-playground.lambdatest.io/` | Site under test |
| `browser` | `edge` | `chrome`, `firefox` or `edge` |
| `headless` | `false` | Run without a window |
| `gridUrl` | empty | Selenium Grid / cloud URL; empty = local browser |
| `timeout` | `15` | Default wait in seconds |
| `recordVideo` | `true` | Record each class to `test-outputs/screen-records/<Class>.mp4` (needs ffmpeg) |

Outputs (git-ignored): `allure-results/`, `test-outputs/logs/`, `test-outputs/reports/index.html` (Extent),
`test-outputs/screenshots/` (taken automatically on failure), `test-outputs/screen-records/`.

## 🪵 Logging & Reporting

- **Log4j** used for logging every step and error during test execution  
- **Allure Reports** integrated for:
  - Step-by-step reporting  
  - Attachments (screenshot on every failure, logs)  
  - Easy debugging via Jenkins

---

## 🔄 Continuous Integration (CI)

- **Jenkins Pipeline** configured to:
  - Pull latest code from GitHub  
  - Run tests using Maven  
  - Generate and publish Allure Reports  
- CI Flow:
  ```
  Code Push → Jenkins Trigger → Build → Test Run → Report Published
  ```

---

## 📊 Test Execution Summary

- Total Test Cases: 61  
- ✅ Passed: 57  
- ❌ Failed: 4  
- **Pass Rate: ~93%**

---

## 🚀 Achievements

- Complete, scalable automation framework  
- Integrated CI/CD best practices  
- Parallel and sequential test execution  
- Realistic test data using Faker  
- Clean, modular, and reusable codebase

---

## 📌 Note

This project simulates real-world testing for an E-commerce website and demonstrates best practices in test automation.
