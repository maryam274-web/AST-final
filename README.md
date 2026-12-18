# Shopping Cart — Cucumber BDD Project

## Setup
- Java version: 21 (compiled targeting Java 17 compatibility)
- Build tool: Maven
- Dependencies: Cucumber 7 (cucumber-java, cucumber-junit-platform-engine), JUnit 5 (Platform Suite), cucumber-picocontainer

## How to run all tests

    mvn clean test

By default, `@negative` tagged scenarios are excluded (see `junit-platform.properties`).

## How to run a specific tag group
PowerShell requires the full `-D...` argument wrapped in quotes:

    mvn test "-Dcucumber.filter.tags=@smoke"
    mvn test "-Dcucumber.filter.tags=@negative"
    mvn test "-Dcucumber.filter.tags=not @negative"

## Reporting
HTML and JSON reports are generated after every run at:

    target/cucumber-report.html
    target/cucumber-report.json

## Project structure

    src/main/java/shop/Cart.java                  -> business logic (catalogue, discounts, shipping)
    src/test/resources/features/cart.feature      -> Gherkin scenarios, Background, Scenario Outlines, tags
    src/test/resources/junit-platform.properties  -> default tag filter + reporting config
    src/test/java/shop/RunCucumberTest.java       -> JUnit 5 runner (Suite + Cucumber engine)
    src/test/java/shop/steps/CartSteps.java       -> step definitions, custom {money} parameter type, DataTable step
    src/test/java/shop/steps/World.java           -> shared state (cart + caught exception) injected via picocontainer
    src/test/java/shop/steps/Hooks.java           -> @Before/@After/@AfterStep hooks

## Notes
- `World` holds the shared `Cart` instance and any caught exception, and is constructor-injected into both `CartSteps` and `Hooks` via `cucumber-picocontainer`, so all step classes see consistent state within a scenario.
- `@Before` resets the cart and clears any previously caught exception before every scenario; `@AfterStep` logs the cart's state via `scenario.log(...)` whenever a step fails.
- Tags used: `@smoke` (fast core checks), `@regression` (full behavior coverage), `@negative` (error-path scenarios).
- Scenarios cover: adding/removing items, quantity limits, subtotal/shipping/discount calculations (via Scenario Outline + Examples), a DataTable-driven multi-item add, a custom Cucumber parameter type (`{money}`), and exception-based negative cases using the shared `World`.