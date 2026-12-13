# Selenium Test Automation Framework

A reusable **Java 21 + Selenium 4 + TestNG + Maven** UI test framework that works with **any website**.
You write page objects and tests, and the framework handles the browser, config, waits, logging, screenshots, video and reports.

👨‍💻 Developed by: Mohamed Kabeel

## 📦 What is in this repo

| Module | What it is |
|--------|-----------|
| [`framework-core`](framework-core) | The framework itself. It has no site-specific code. Other projects depend on this jar. |
| [`project-template`](project-template) | An empty starter for a new website. Copy it, set `baseUrl`, and start writing tests. |
| [`lambdatest-example`](lambdatest-example) | A full example: 60+ tests for [ecommerce-playground.lambdatest.io](https://ecommerce-playground.lambdatest.io) built on the core. |

## ✨ Features

- **Page Object Model** with fluent, chainable pages (`BasePage<T>`)
- **`BaseTest`**: starts and quits the browser, opens `baseUrl` before each test and attaches the listeners, so a test class only contains tests
- **Config without code changes**: `config.properties`, `-Dkey=value` or env vars (`browser`, `headless`, `baseUrl`, `gridUrl`, `timeout`…)
- Chrome / Firefox / Edge, headless, local or **Selenium Grid / cloud**
- **Thread-safe** driver (ThreadLocal) for parallel runs
- Built-in waits on every action, so tests need no `Thread.sleep`
- JSON test data (`TestDataReader`) + Faker
- **Allure** (steps, logs, screenshot on failure) and **Extent** HTML report
- log4j2 logs and optional video of each test class

## 🚀 Quick start

```bash
git clone https://github.com/mohamed-kabeel/LambdaTest-AutmationProject.git
cd LambdaTest-AutmationProject
mvn install -DskipTests                 # builds framework-core and installs it in ~/.m2

mvn test -pl project-template           # runs the starter test
mvn test -pl lambdatest-example -Psmoke # runs the example smoke suite
mvn allure:serve -pl lambdatest-example # opens the Allure report
```

## 🆕 Use it for a new website

See **[CONTRIBUTING.md → Start a new project](CONTRIBUTING.md#1-start-a-new-project-for-any-website)**. In short:

1. Copy `project-template/` to `my-site-tests/`, change `artifactId`, add it to `<modules>` in the root `pom.xml`
   (or use it as a separate repo that depends on `com.kabeel:framework-core:1.0.0`).
2. Set `baseUrl` in `src/test/resources/config.properties`.
3. Add pages in `pages/`, tests in `tests/` (extend `BaseTest`), and data in `testdata/`.
4. Run it with `mvn test -pl my-site-tests`.

## ⚙️ Configuration

Defaults live in `framework-core/src/main/resources/framework-defaults.properties`. Each project overrides them in its own
`src/test/resources/config.properties`, and the command line wins over both.

| Key | Default | Meaning |
|-----|---------|---------|
| `baseUrl` | *(required)* | Site under test |
| `browser` | `chrome` | `chrome`, `firefox`, `edge` |
| `headless` | `false` | Run without a window |
| `gridUrl` | empty | Selenium Grid / cloud URL; empty = local browser |
| `timeout` / `polling` | `15` s / `200` ms | Default waits |
| `recordVideo` | `false` | Video per test class (needs ffmpeg) |
| `testDataDir` | `src/test/resources/testdata/` | JSON data folder |
| `report.name` / `report.tester` | | Extent report info |

Example: `mvn test -pl my-site-tests -Dbrowser=firefox -Dheadless=true -DbaseUrl=https://staging.my-site.com/`

Outputs go to each project's folder (git-ignored): `allure-results/`, `test-outputs/logs`, `test-outputs/reports/index.html`,
`test-outputs/screenshots`, `test-outputs/screen-records`.

## 🧱 Framework structure

```
framework-core/src/main/java/com/kabeel/framework/
├── config/     ConfigReader
├── driver/     BrowserFactory, DriverManager
├── base/       BaseTest, BasePage
├── utils/      ElementActions, ElementUtils, WaitUtils, TestDataReader, JsonUtils, Log,
│               ScreenshotUtils, ScreenRecorderUtils, VideoUtils, ExtentManager, FileUtilsCustom
└── listeners/  SuiteListener, IInvokedMethodListener, TestListener
```

How to add pages and tests, and the rules to follow, are in **[CONTRIBUTING.md](CONTRIBUTING.md)**.
