# Automation Final – DemoWebShop (Selenium + TestNG)

Single Maven project (Java 25, Selenium 4.51, TestNG 7.12). Each team member owns one package.
Everything shared lives in `common` – there is exactly **one** `BasePage` and **one** `BaseTest`.

| Package (`com.demowebshop.<x>`) | Content |
|---|---|
| `common`     | `BasePage` (all wait/click/type helpers), `BaseTest` (Chrome + `soft`), `EdgeBaseTest` (Edge, one session per class) |
| `catalog`    | `CatalogPage`, `CatalogTest` |
| `search`     | `SearchPage`, `SearchTest` |
| `cart`       | `ShoppingCartPage`, `ShoppingCartTest` |
| `checkout`   | `CheckoutLocators` (ALL checkout locators), `CheckoutPage`, `ConfirmCheckoutPage`, `BillingTest`, `CheckoutTest`, `ConfirmCheckoutTest` |
| `account`    | `AccountPage`, `LoginPage`, `RegisterPage` (also used by checkout), `HomePage`, `AccountModuleTests`, `HomeTest` |
| `theinternet`| the-internet pages + tests |
| `practice`   | training leftovers (PastWork scripts, automationexercise pages/tests). **Excluded from `mvn test`.** |

## Rules
- Page objects extend `com.demowebshop.common.BasePage` – do not create another base page.
- Chrome tests extend `com.demowebshop.common.BaseTest`; tests that use `soft` must end with `soft.assertAll()`.
- Checkout locators go only in `CheckoutLocators` (UPPER_SNAKE_CASE, in flow order) - never inside a page or test.
- Need a new shared helper? Add it to `common`.

## Run
```
mvn test                                   # everything except practice
mvn test -Dtest='com.demowebshop.cart.*'   # one module
```
