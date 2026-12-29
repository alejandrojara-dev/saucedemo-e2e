# saucedemo-e2e

End-to-end UI test suite for [Sauce Demo](https://www.saucedemo.com), built with Java, Playwright and JUnit 5 using the Page Object Model.

## Tech stack

- Java 21
- Playwright for Java
- JUnit 5 (including parameterized tests)
- Maven

## What's covered

17 tests run, 1 is disabled because of a known bug.

| Area | What is tested | Tests |
|------|----------------|-------|
| Login | Valid login, locked-out user, invalid passwords (empty, wrong case, trailing space, missing letter, only spaces) | 7 |
| Inventory | Products page title, cart badge after adding a product | 2 |
| Cart | One and several products shown in the cart, checkout blocked for an empty cart (disabled, known bug) | 2 + 1 |
| Checkout | Full purchase, order total = item total + tax, required fields, cart is empty after purchase | 6 |

## Design

- **Page Object Model:** each screen has its own class in `pages/` with private locators and public actions. Tests in `tests/` only describe the user flow and the expected result.
- **Stable locators:** elements are found by their `data-test` attribute, which is less likely to change than CSS classes or text.
- **Shared setup:** `BaseTest` opens and closes the browser for every test, so each test runs in isolation.
- **Data-driven tests:** repeated scenarios with different inputs use `@ParameterizedTest` and `@CsvSource`.
- **Money as BigDecimal:** prices are parsed as `BigDecimal` to avoid rounding errors when checking totals.

## Bugs found

**Checkout is allowed with an empty cart.** The Checkout button is shown when the cart is empty, and the user can finish an order with no products. Expected: the button is hidden or disabled, with a message saying the cart is empty.

The test `shouldNotAllowCheckoutWithEmptyCart` describes the expected behavior. It is marked `@Disabled` with the bug description, so the suite stays green while the bug stays visible in the report. When the bug is fixed, removing `@Disabled` turns it into a regression test.

## How to run

Requirements: Java 21 and Maven.

```bash
git clone https://github.com/alejandrojara-dev/saucedemo-e2e.git
cd saucedemo-e2e
mvn test
```

Playwright downloads the browsers on the first run. Tests run in a visible Chromium window.

## Next steps

- Run headless in GitHub Actions on every pull request
- HTML test reports
