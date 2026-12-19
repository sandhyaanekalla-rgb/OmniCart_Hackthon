# AI Usage Log

## Prompt and assistance record
- User-supplied project brief: requested a multi-stack e-commerce quality capstone with design documentation, Selenium/TestNG/Cucumber, Playwright, PyTest, REST Assured, JMeter, SQLite ETL and Jenkins.
- AI assistance: generated initial module structure, example tests, data model, flow diagrams, and execution guidance.

## Human review required
- Confirm demo-site locators and checkout arithmetic against the live site.
- Confirm DummyJSON endpoint status codes and remember write operations are simulated.
- Review browser/driver compatibility and local Windows paths.
- Review JMeter load profile against an authorized test environment; do not use against production.
- Review SQL business rules and sample data against the intended retail contract.

## Self-healing notes
No automatic locator self-healing is enabled. A failing locator must be investigated and reviewed; tests must not silently rewrite selectors or suppress assertions. Record the original failure, root cause, code change and rerun evidence here.
