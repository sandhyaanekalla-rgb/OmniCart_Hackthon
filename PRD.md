# Product Requirements Document — OmniCart QA

## Problem and objective
Demonstrate a reproducible quality-engineering workflow spanning browser UI, BDD, API, performance, ETL and CI. The product under test is a representative retail journey; the suite validates critical customer and data-integrity outcomes.

## Users
QA/SDET engineers, developers, data engineers and CI maintainers.

## Scope
Included: login, inventory sorting, cart, checkout totals; negative login scenarios; product/cart API requests; cross-tool API/UI check; CSV ingestion to SQLite; data-quality SQL; load/spike test plan; CI pipeline and defect documentation.
Excluded: real payments, production customer data, real order fulfilment, durable DummyJSON mutations, cloud infrastructure provisioning and security certification.

## Functional requirements
FR-01 Authenticate with valid demo credentials. FR-02 Reject locked-out/empty/wrong-password login. FR-03 Sort inventory ascending by price. FR-04 Add two products and validate cart count. FR-05 Complete checkout form and validate subtotal + tax = total. FR-06 Exercise product/cart API endpoints and negative IDs. FR-07 Load CSV rows into staging, dimensions and facts. FR-08 detect duplicate, null, invalid, orphan and outlier records.

## Non-functional requirements
Use explicit waits; no fixed sleeps. Tests are independently runnable. Secrets are externalized. Reports are retained. ETL is deterministic and repeatable. Performance thresholds are indicative and environment-dependent. UI/report typography uses Times New Roman; code uses monospace.

## Acceptance criteria
Each TC-01–TC-07 has an executable implementation or a documented external prerequisite. Data checks return nonzero on violations. Build/test evidence records exact command, exit code and observed counts. No test result is predeclared as passed.
