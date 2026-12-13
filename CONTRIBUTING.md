# Framework guide

This file is the contract for everyone who uses this framework, people and AI assistants alike.
- To test a **new website**, follow section 1.
- To **test part X** of a site that already has a project, follow section 3.

## 1. Start a new project (for any website)

### Option A: a module in this repo (simplest)

```bash
cp -r project-template my-site-tests
```

1. In `my-site-tests/pom.xml`, change `<artifactId>project-template</artifactId>` to `<artifactId>my-site-tests</artifactId>`.
2. In the root `pom.xml`, add `<module>my-site-tests</module>` under `<modules>`.
3. In `my-site-tests/src/test/resources/config.properties`, set `baseUrl=https://my-site.com/` (plus `browser`, etc.).
4. Once you have your own pages and tests, delete the example `HomePage`/`HomeTests`/`home.json` and update `suites/regression.xml`.
5. Run it with `mvn test -pl my-site-tests -am`.

### Option B: a separate repo

1. Build the core once with `mvn install -DskipTests` in this repo. It installs `com.kabeel:framework-core:1.0.0` in `~/.m2`.
2. Copy `project-template/` as the new repo's root. In its `pom.xml`, delete the `<parent>` block, add `groupId`/`version`, and add:
   ```xml
   <properties>
       <maven.compiler.release>21</maven.compiler.release>
       <aspectj.version>1.9.23</aspectj.version>
       <testNGSuite>suites/regression.xml</testNGSuite>
   </properties>
   <dependencies>
       <dependency>
           <groupId>com.kabeel</groupId>
           <artifactId>framework-core</artifactId>
           <version>1.0.0</version>
       </dependency>
   </dependencies>
   ```
   Then copy the `maven-surefire-plugin` and `allure-maven` configuration from the root `pom.xml` `<pluginManagement>` into `<build><plugins>`.
3. Continue from step 3 of option A.

### Project layout (same for every project)

```
my-site-tests/
├── pom.xml                                  depends on framework-core
├── suites/regression.xml                    TestNG suites (add smoke.xml, parallel.xml… as needed)
└── src/test/
    ├── java/pages/SiteBasePage.java         header/menu shared by every page of THIS site
    ├── java/pages/XxxPage.java              one class per page
    ├── java/flows/XxxFlow.java              steps reused by many test classes (login, add to cart…)
    ├── java/tests/XxxTests.java             test classes, extend BaseTest
    ├── resources/config.properties          baseUrl + overrides
    └── resources/testdata/xxx.json          test data
```

## 2. What the framework gives you (`framework-core`)

| Class | Use it for |
|-------|-----------|
| `base.BaseTest` | Parent of every test class. It provides `driver`, `testData("file")`, `open("path")` and `clearCookies()`. |
| `base.BasePage<T>` | Parent of every page. It provides `click`, `type`, `typeAndEnter`, `selectByValue/VisibleText/Index`, `hover`, `getText`, `getTexts`, `getAttribute`, `isDisplayed`, `waitForVisible`, `waitForUrlContains`, `open`, `getTitle`, `getCurrentUrl`, `softAssert` and `assertAll()`. |
| `config.ConfigReader` | `ConfigReader.url("path")`, `baseUrl()`, and `get("myKey")` for your own keys. |
| `utils.ElementActions` / `ElementUtils` / `WaitUtils` | Static helpers for when you need more than `BasePage` offers. |
| `utils.TestDataReader` | `data.get("user.email")` and `data.set("user.email", value)`. |
| `utils.Log` | `Log.info("…")` writes to the console, the log file and Allure. |
| `utils.ScreenshotUtils` | `ScreenshotUtils.capture(driver, "name")`. It also runs on its own for every failure. |

Who may use what:

| Layer | Uses | Never |
|-------|------|-------|
| `tests` | pages, flows, `testData`, TestNG/Allure asserts | `driver.findElement`, `By`, `Thread.sleep`, creating/quitting a driver |
| `flows` | pages, `TestDataReader` | locators |
| `pages` | `BasePage` helpers, `ElementActions`, `Log` | test data files, creating a driver, `Thread.sleep` |
| `framework-core` | Selenium, TestNG | anything specific to one website |

## 3. Add a test for part X of the site

Example: "test the Contact page".

### Step 1: the Page Object in `src/test/java/pages/ContactPage.java`

```java
package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContactPage extends SiteBasePage<ContactPage> {

    // 1) Locators: private, at the top, named <thing><Type>. Prefer id → css → xpath.
    private final By nameInput    = By.id("name");
    private final By emailInput   = By.id("email");
    private final By messageInput = By.id("message");
    private final By sendBtn      = By.cssSelector("button[type='submit']");
    private final By successAlert = By.cssSelector(".alert-success");
    private final By fieldErrors  = By.cssSelector(".invalid-feedback");

    public ContactPage(WebDriver driver) {
        super(driver);
    }

    // 2) One @Step per user action. Return this, or the next page.
    @Step("Fill the contact form")
    public ContactPage fillForm(String name, String email, String message) {
        type(nameInput, name);
        type(emailInput, email);
        type(messageInput, message);
        return this;
    }

    @Step("Send the form")
    public ContactPage clickSend() {
        click(sendBtn);
        return this;
    }

    // 3) Getters for the test's assertions
    public boolean isSuccessShown() {
        return isDisplayed(successAlert);
    }

    // 4) Optional soft checks; the test ends the chain with assertAll()
    @Step("Verify field errors are shown")
    public ContactPage verifyErrorsShown() {
        softAssert.assertFalse(getTexts(fieldErrors).isEmpty(), "Field errors should be shown");
        return this;
    }
}
```

### Step 2: test data in `src/test/resources/testdata/contact.json`

```json
{
  "valid":   { "name": "Mohamed", "email": "test@mail.com", "message": "Hello from the framework" },
  "invalid": { "name": "", "email": "wrong@", "message": "" }
}
```

### Step 3: the test class in `src/test/java/tests/ContactTests.java`

```java
package tests;

import com.kabeel.framework.base.BaseTest;
import com.kabeel.framework.utils.TestDataReader;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.ContactPage;

@Epic("My Site")
@Feature("Contact form")
public class ContactTests extends BaseTest {

    private final TestDataReader data = testData("contact");
    private ContactPage contact;

    @BeforeMethod                      // BaseTest has already opened baseUrl
    public void openContactPage() {
        contact = new ContactPage(driver).open("contact");
    }

    @Test(description = "Valid message is sent")
    @Severity(SeverityLevel.CRITICAL)
    public void validMessageIsSent() {
        contact.fillForm(data.get("valid.name"), data.get("valid.email"), data.get("valid.message"))
               .clickSend();
        Assert.assertTrue(contact.isSuccessShown(), "Success message should be shown");
    }

    @Test(description = "Invalid form shows errors")
    public void invalidFormShowsErrors() {
        contact.fillForm(data.get("invalid.name"), data.get("invalid.email"), data.get("invalid.message"))
               .clickSend()
               .verifyErrorsShown()
               .assertAll();
    }
}
```

### Step 4: register the class in `suites/*.xml`

```xml
<class name="tests.ContactTests"/>
```

### Step 5: run it

```bash
mvn test -pl my-site-tests -Dtest=ContactTests -Dsurefire.failIfNoSpecifiedTests=false
mvn test -pl my-site-tests                         # the whole regression suite
```

## 4. Rules (checklist before you commit)

- [ ] The page is in `pages/` and extends `SiteBasePage<…>` (or `BasePage<…>`). The test is in `tests/` and extends `BaseTest`. Data is in `testdata/`, and shared steps are in `flows/`.
- [ ] A test class never creates or quits a driver, never adds listeners, and never calls another test class.
- [ ] Test classes have `@Epic`/`@Feature`, and tests have a `description` and/or `@Story`/`@Severity`.
- [ ] Never use `Thread.sleep`, `System.out.println` (use `Log.info`), a hard-coded host (use `open("path")` / `ConfigReader.url("path")`), or a file path (use `testData("name")`).
- [ ] For several checks in one test, use `SoftAssert`, or the page's `verifyXxx()…assertAll()`.
- [ ] Classes that must start every test logged out add `@AfterMethod(alwaysRun = true) public void logout() { clearCookies(); }`.
- [ ] The new class is added to the suite XML.
- [ ] `mvn -q install -DskipTests` passes from the repo root.
- [ ] Nothing site-specific goes into `framework-core`. If a helper would help every site, add it to `BasePage` or `utils` with no hard-coded locators or URLs.

For a complete real-world example (60+ tests, flows, data providers, parallel suites), see [`lambdatest-example`](lambdatest-example).
