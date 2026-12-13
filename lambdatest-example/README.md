
# 🛒 E-commerce Playground - Automation Testing Project

🔧 Automated end-to-end testing for [ecommerce-playground.lambdatest.io](https://ecommerce-playground.lambdatest.io)  
👨‍💻 Developed by: Mohamed Kabeel

---

## ✅ What Was Done

- Built on the reusable framework in this repo (**Java, Selenium, TestNG, Maven**)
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

## 🧱 Structure

This module is an **example project** built on [`framework-core`](../framework-core). It only contains what is specific to this site:

```
lambdatest-example/
├── src/test/java/pages/      StoreBasePage (site header/menu) → AccountBase → XxxPage
├── src/test/java/flows/      LoginFlow
├── src/test/java/tests/      <Feature>Tests (extend com.kabeel.framework.base.BaseTest)
├── src/test/resources/config.properties   baseUrl, browser=edge, recordVideo=true
├── src/test/resources/testdata/           JSON test data
└── suites/                   regression.xml, parallel.xml, smoke.xml
```

## ▶️ Running

```bash
mvn install -DskipTests                          # once, from the repo root
mvn test -pl lambdatest-example                  # regression
mvn test -pl lambdatest-example -Pparallel
mvn test -pl lambdatest-example -Psmoke
mvn test -pl lambdatest-example -Dbrowser=chrome -Dheadless=true
```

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
