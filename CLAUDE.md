# Instructions for AI assistants working in this repo

This repo is a generic Java 21 + Selenium 4 + TestNG + Maven UI test framework (multi-module):
- `framework-core`: the reusable framework (`com.kabeel.framework.*`). It must stay free of site-specific code.
- `project-template`: a starter to copy for a new website.
- `lambdatest-example`: an example project for ecommerce-playground.lambdatest.io.

Always read `CONTRIBUTING.md` first and follow it exactly.

- **"Make a project for site Y"**: follow CONTRIBUTING section 1 (copy `project-template`, set `baseUrl`, register the module).
- **"Test part X"**: follow CONTRIBUTING section 3 in that site's project. Page object goes in `pages/` (extends the site's
  `SiteBasePage`/`BasePage`), test in `tests/<Feature>Tests.java` (extends `BaseTest`), data in `testdata/<feature>.json`,
  shared steps in `flows/`, and the class gets registered in `suites/*.xml`.
- Reuse what exists first: the `BasePage` helpers, the site's base page (header/menu), existing flows.
- Never create or quit a WebDriver in a test, and never use `Thread.sleep`, `System.out.println`, full URLs or file paths.
  Use `open("path")`, `ConfigReader.url(...)`, `testData(...)`, `Log.info(...)`.
- Run `mvn -q install -DskipTests` from the root before committing. Browser runs need network access to the site under test.
