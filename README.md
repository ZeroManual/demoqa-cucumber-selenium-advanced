# DemoQA Cucumber Selenium Advanced Framework

This is a senior-level practice project for Selenium WebDriver, Cucumber JVM, TestNG, PicoContainer dependency injection, hooks, background, scenario outline, examples, data tables, doc strings, custom parameter types, regex steps, tags, suite execution, feature execution, rerun, and parallel execution.

## Requirements

- JDK 21 LTS
- Maven 3.9+
- Google Chrome, Microsoft Edge, or Firefox

## Common commands

```powershell
mvn clean test
mvn clean test "-Dtest=TestRunner"
mvn clean test "-Dcucumber.filter.tags=@smoke"
mvn clean test "-Dcucumber.filter.tags=@smoke and not @wip"
mvn clean test "-Dcucumber.filter.name=Submitted name and email are displayed"
mvn clean test "-Dcucumber.features=src/test/resources/features/01_text_box_basics.feature"
mvn clean test "-Dcucumber.features=src/test/resources/features/01_text_box_basics.feature:11"
mvn clean test "-Dcucumber.features=src/test/resources/features/01_text_box_basics.feature,src/test/resources/features/04_regex_expressions_and_text_content.feature"
mvn clean test -Psmoke-suite
mvn clean test -Pparallel-suite
mvn clean test "-Dtest=FailedRunner"
mvn clean test "-Dbrowser=edge" "-Dheadless=true" "-Dcucumber.filter.tags=@smoke"
```

## Reports

- HTML: `target/cucumber-report.html`
- JSON: `target/cucumber.json`
- JUnit XML: `target/cucumber.xml`
- Failed scenario rerun file: `target/rerun.txt`
- Screenshots: `target/screenshots`

## Execution order reminder

For every scenario or every Scenario Outline example row:

1. Cucumber selects scenario using feature path, name filter, or tag filter.
2. PicoContainer creates fresh glue/page/context objects for that scenario.
3. `@BeforeAll` runs once before the entire run.
4. Matching `@Before` hooks run from lower order to higher order.
5. `Background` steps run.
6. Scenario steps run.
7. Matching `@After` hooks run from higher order to lower order.
8. `@AfterAll` runs once after the entire run.

## CI/CD

A GitHub Actions smoke workflow is included at:

```text
.github/workflows/cucumber-smoke.yml
```

It runs `@smoke` tests in headless Chrome and uploads Cucumber reports as build artifacts.
