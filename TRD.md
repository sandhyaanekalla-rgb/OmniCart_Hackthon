
# Technical Requirements Document

## Stack
Java 21, Maven, Selenium 4, TestNG, Cucumber 7, Log4j2, REST Assured; Node 20 and Playwright; Python 3.10+, Selenium and PyTest; JMeter 5.6+; SQLite.

## Architecture
Independent modules share target-system contracts, not runtime state. Java UI uses Page Objects and explicit waits. Cucumber delegates to the same page layer. REST Assured uses a reusable request specification and response JsonPath. Playwright uses page objects and its built-in API request fixture. Python uses a function-scoped WebDriver fixture. ETL loads raw records into staging, upserts customer dimension and writes facts in a transaction.

## API contract
Base URL `https://dummyjson.com`. Product reads use `/products` and `/products/{id}`. Cart create/update/delete use `/carts/add`, `/carts/{id}`. DummyJSON write endpoints return simulated responses; do not interpret them as persisted CRUD state. Assertions accept documented 200/201 success responses and test invalid identifiers for 404 where the service supports it.

## ETL contract
CSV columns: order_ref, customer_email, customer_name, product_id, order_date, quantity, unit_price, discount. Staging preserves source values; facts reference a unique customer dimension row. Discount is a fraction in [0, 0.5]. Invalid rows fail fast.

## CI
Jenkins stages install/build, Java tests, JS/Python tests, JMeter, ETL checks and archive. Tool availability and external network access are agent prerequisites. Do not run high-load tests against production systems.
