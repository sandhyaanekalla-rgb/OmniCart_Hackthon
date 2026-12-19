# OmniCart AI — Quality Engineering Capstone

A multi-tool demonstration suite using public demo endpoints and a local SQLite retail warehouse. External services are dependencies, not controlled test fixtures; API mutations on DummyJSON are simulated and are not persisted.

## Architecture
- `ui-selenium-bdd`: Java 21, Maven, Selenium, TestNG, Cucumber, Log4j2 and POM.
- `ui-playwright-js`: Playwright POM and API-request/UI hybrid test.
- `ui-python-pytest`: Selenium/PyTest smoke tests.
- `api-restassured`: REST Assured CRUD-style checks against DummyJSON.
- `perf-jmeter`: load/spike JMeter plan and CSV input.
- `etl-sql-validation`: deterministic CSV-to-SQLite ETL and data checks.

## Prerequisites
Java 21+, Maven 3.9+, Node.js 20+, Python 3.10+, pip, Apache JMeter 5.6+, Chrome, and network access to `saucedemo.com`, `dummyjson.com`, and package registries. On Windows, install matching ChromeDriver and update the path in `ui-selenium-bdd/src/test/java/omnicart/support/DriverFactory.java` and `ui-python-pytest/conftest.py` if needed.

The configured Windows ChromeDriver path is `C:\WebDriver\chromedriver-win64\chromedriver-win64\chromedriver.exe`. Selenium Manager fallback is intentionally not relied on.

## Run from project root (PowerShell)
```powershell
cd ui-selenium-bdd; mvn clean test; cd ..
cd api-restassured; mvn clean test; cd ..
cd ui-playwright-js; npm install; npx playwright install chromium; npx playwright test; cd ..
cd ui-python-pytest; py -m pip install -r requirements.txt; py -m pytest -m smoke -v; cd ..
cd etl-sql-validation; py etl_load.py; py run_checks.py; cd ..
jmeter -n -t perf-jmeter/omnicart_load_spike.jmx -JHOST=dummyjson.com -JPROTOCOL=https -l perf-jmeter/results.jtl -e -o perf-jmeter/html-report
```

Run commands separately so each exit code is visible. JMeter output directory must not already exist. The JMeter plan has external-network variability; use a controlled environment for meaningful performance conclusions.

## Reports
- Cucumber HTML: `ui-selenium-bdd/target/cucumber-reports.html`
- TestNG/Surefire: module `target/surefire-reports/`
- Playwright: `ui-playwright-js/playwright-report/` and `test-results/`
- PyTest: terminal output and `ui-python-pytest/reports/`
- JMeter: `perf-jmeter/html-report/`
- ETL database: `etl-sql-validation/retail_dwh.db`

## Rubric mapping
TC-01 Selenium/Playwright checkout flow; TC-02 Cucumber negative login outline; TC-03 REST Assured CRUD and negative cases; TC-04 Playwright request/UI hybrid; TC-05 parametrized PyTest; TC-06 JMeter load/spike; TC-07 SQLite ETL and SQL checks.

## Known environment caveats
DummyJSON is a demo API: write operations are simulated. Saucedemo may change and its test credentials are public demo credentials. The exact tax/checkout behavior is asserted against the site's displayed values rather than assuming a jurisdictional tax rate. No result in this repository should be described as passed until its command has been executed in your environment.
