# Framework guide: structure and how to add a test

This file is the contract for everyone who adds tests here, people and AI assistants alike.
When someone says "test part X", follow these steps and nothing else.

## 1. Layers

```
src/main/java/
├── config/ConfigReader.java       ← reads config.properties (+ -D overrides, env vars)
├── driver/
│   ├── BrowserFactory.java        ← builds Chrome / Firefox / Edge (local or Grid)
│   └── DriverManager.java         ← ThreadLocal driver: createDriver / getDriver / quitDriver
├── pages/                         ← Page Objects ONLY (locators + actions, no test logic)
│   ├── BasePage.java              ← header/nav of every page + helpers + per-page SoftAssert
│   ├── AccountBase.java           ← "My account" side menu, extends BasePage
│   └── XxxPage.java
└── utilities/                     ← generic helpers, no knowledge of the site
    ├── ElementActions.java        ← click / type / select… every action waits first
    ├── ElementUtils.java          ← hover, scroll, isDisplayed, jsClick
    ├── WaitUtils.java             ← waits (timeout from config)
    ├── TestDataReader.java        ← JSON test data
    ├── JsonUtils.java             ← raw JSON read/write
    ├── Log.java                   ← log4j + Allure attachment
    ├── ScreenshotUtils.java       ← screenshot → test-outputs/screenshots + Allure
    ├── ScreenRecorderUtils.java / VideoUtils.java  ← video of each test class
    ├── ExtentManager.java         ← Extent HTML report
    └── FileUtilsCustom.java

src/main/resources/
├── config.properties              ← baseUrl, browser, headless, timeout, recordVideo…
└── log4j2.properties

src/test/java/
├── base/BaseTest.java             ← every test class extends this (driver, URL, video, listeners)
├── flows/                         ← reusable multi-page steps (LoginFlow…)
├── listener/                      ← TestNG listeners (attached by BaseTest)
└── tests/                         ← test classes: <Feature>Tests.java

src/test/resources/testdata/       ← <feature>.json test data
src/testRunner/                    ← TestNG suites: sequential.xml, parallel.xml, smoke.xml
```

What each layer may depend on:

| Layer | Uses | Never |
|-------|------|-------|
| `tests` | `pages`, `flows`, `TestDataReader`, TestNG/Allure asserts | `driver.findElement`, `By`, `Thread.sleep`, creating a driver |
| `flows` | `pages`, `TestDataReader` | locators |
| `pages` | `ElementActions`, `ElementUtils`, `WaitUtils`, `Log` | test data files, creating a driver, `Thread.sleep` |
| `utilities` | Selenium, `config` | `pages`, `tests` |

## 2. Adding a test for a new part of the site

Example: "test the Compare page" (today `ComparePage` is an empty stub, so this is exactly what you would write).

### Step 1: Page Object in `src/main/java/pages/ComparePage.java`

```java
package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ComparePage extends BasePage<ComparePage> {      // or AccountBase<…> for "My account" pages

    // 1) Locators: private, at the top, named <thing><Type>
    private final By productNames = By.cssSelector("#content table tbody tr:first-child a strong");
    private final By removeBtn    = By.cssSelector("#content a.btn-danger");
    private final By successAlert = By.cssSelector(".alert-success");

    public ComparePage(WebDriver driver) {
        super(driver);
    }

    // 2) Actions: one @Step per user action, return a page so calls chain
    @Step("Remove the first product from compare")
    public ComparePage clickRemoveBtn() {
        click(removeBtn);                 // BasePage helper → ElementActions.clickButton (waits + scrolls)
        return this;
    }

    // Navigation to another page returns that page
    @Step("Open the cart from the header")
    public ShoppingCartPage openCart() {
        clickCartBtn();
        return new ShoppingCartPage(driver);
    }

    // 3) Getters for assertions in the test
    public String getFirstProductName() {
        return getText(productNames);
    }

    // 4) Optional soft checks: add to softAssert, the test calls assertAll()
    @Step("Verify success alert is shown")
    public ComparePage verifySuccessAlert() {
        softAssert.assertTrue(isDisplayed(successAlert), "Success alert should be shown");
        return this;
    }
}
```

Rules for pages:
- Extend `BasePage<YourPage>` (or `AccountBase<YourPage>` for pages that have the My account menu).
- Locators are `private By`. Prefer `id` → `css` → `xpath`. Locators built from a parameter go in a small `private By xxx(String name)` method.
- Each public method is one user action with `@Step("…")`, and returns `this` or the next page.
- Use the helpers (`click`, `type`, `getText`, `isDisplayed`, `waitForUrlContains`) or `ElementActions.*`. They already wait, so no `Thread.sleep`.
- Hard asserts (`Assert.*`) belong in tests. A page may collect soft checks in `softAssert`.

### Step 2: Test data in `src/test/resources/testdata/compare.json` (when the test needs data)

```json
{
  "validProduct": { "name": "iMac" },
  "otherProduct": { "name": "HTC Touch HD" }
}
```

### Step 3: Test class in `src/test/java/tests/CompareTests.java`

```java
package tests;

import base.BaseTest;
import flows.LoginFlow;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.ComparePage;
import pages.HomePage;
import utilities.TestDataReader;

@Epic("E-Commerce")
@Feature("Product Compare")
public class CompareTests extends BaseTest {

    private final TestDataReader data = testData("compare");

    // Optional: once-per-class preconditions (BaseTest already started the browser)
    @BeforeClass
    public void login() {
        LoginFlow.loginWithValidUser(driver);
    }

    // Optional: per-test preconditions (BaseTest already opened baseUrl)
    @BeforeMethod
    public void addProductToCompare() {
        String product = data.get("validProduct.name");
        new HomePage(driver).hoverTopProduct(product)
                            .clickTopCompare(product);
    }

    @Test(description = "Product added to compare is listed")
    @Story("Add to compare")
    @Severity(SeverityLevel.NORMAL)
    public void productIsListedInCompare() {
        ComparePage compare = new HomePage(driver).clickAlertCompareBtn();
        Assert.assertEquals(compare.getFirstProductName(), data.get("validProduct.name"));
    }
}
```

Rules for tests:
- `extends BaseTest`. Do not create, maximize or quit the driver, and do not add listeners: BaseTest does all of it.
- Class name `<Feature>Tests`, method name says the expected behaviour (`invalidPasswordShowsError`).
- Every test starts on `baseUrl` (BaseTest `@BeforeMethod`). Use `open("index.php?route=…")` to jump to a page.
- Steps shared by several classes (login, add to cart) go in `flows/`. A test class must not call another test class.
- Data comes from `testData("<file>")`, never hard-coded paths. Random data: `new Faker()`, then `data.set(...)` if it must be reused.
- Expected URLs use `ConfigReader.url("index.php?route=…")`, never the full host.
- Several checks in one test: `SoftAssert` (local variable) or the page's `verifyXxx()…assertAll()`.
- Classes that must start every test logged out add:
  ```java
  @AfterMethod(alwaysRun = true)
  public void logout() { clearCookies(); }
  ```

### Step 4: Register the class in the suites

Add `<class name="tests.CompareTests"/>` to `src/testRunner/sequential.xml` and `parallel.xml`
(and `smoke.xml` if it is a smoke test).

### Step 5: Run it

```bash
mvn test -Dtest=CompareTests                       # just this class
mvn test -Dtest=CompareTests -Dbrowser=chrome -Dheadless=true
mvn test                                           # full sequential suite
mvn test -Pparallel                                # full suite in parallel
mvn allure:serve                                   # open the Allure report
```

## 3. Checklist before you commit

- [ ] Page in `pages/`, test in `tests/`, data in `testdata/`, shared steps in `flows/`
- [ ] Test class extends `BaseTest`, has `@Epic/@Feature`, each test has `@Story/@Severity` or `description`
- [ ] No `Thread.sleep`, no `System.out.println` (use `Log.info`), no hard-coded URL host or file path
- [ ] Class added to the suite XML files
- [ ] `mvn test-compile` passes
