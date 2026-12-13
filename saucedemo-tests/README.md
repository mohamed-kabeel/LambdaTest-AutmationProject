# SauceDemo tests

Tests for https://www.saucedemo.com/ built on `framework-core`.

| Test | Data | Expected |
|------|------|----------|
| `validLoginOpensProductsPage` | `standard_user` / `secret_sauce` | Lands on `inventory.html`, title "Products" |
| `invalidLoginShowsError` | `wrong_user` / `wrong_password` | "Epic sadface: Username and password do not match any user in this service" |
| `emptyLoginShowsError` | empty / empty | "Epic sadface: Username is required" |

Run from the repo root:

```bash
mvn test -pl saucedemo-tests -am
```

Or from the IDE: open `saucedemo-tests/testng.xml`, right-click → Run (VS Code needs the Java Extension Pack + TestNG Runner; IntelliJ works out of the box).
