# Instructions for AI assistants working in this repo

This is a Java 21 + Selenium 4 + TestNG + Maven UI test framework for https://ecommerce-playground.lambdatest.io.

When asked to "test part X" (a page or feature of the site):

1. Read `CONTRIBUTING.md` and follow it exactly: page object in `src/main/java/pages`, test class in
   `src/test/java/tests/<Feature>Tests.java` extending `base.BaseTest`, data in `src/test/resources/testdata/<feature>.json`,
   shared steps in `src/test/java/flows`, and register the class in `src/testRunner/*.xml`.
2. Reuse what exists before adding new code: header/nav actions are in `BasePage`, account menu in `AccountBase`,
   login in `flows.LoginFlow`, element actions in `utilities.ElementActions`.
3. Never create or quit a WebDriver in a test, never use `Thread.sleep`, `System.out.println`, full URLs or file paths.
   Use `ConfigReader.url(...)`, `testData(...)`, `Log.info(...)`.
4. Run `mvn -q test-compile` before committing. Running the browser tests needs network access to the site.
