# Test Plan

## Objective and approach
Validate the retail journey, API contract, performance behaviour and warehouse integrity using independent automated suites. Prioritize deterministic local checks; treat public demo-site availability as an external dependency.

| ID | Priority | Scenario | Expected result |
|---|---|---|---|
| TC-01 | P0 | Valid login, sort ascending, add two products | Inventory sorted and cart badge is 2 |
| TC-02 | P0 | Locked-out login | Locked-out error visible |
| TC-03 | P0 | Empty username | Required-field error visible |
| TC-04 | P0 | Wrong password | Authentication error visible |
| TC-05 | P0 | Checkout math | Subtotal + tax equals total |
| TC-06 | P0 | GET products | 200 and product collection returned |
| TC-07 | P0 | POST cart | 200/201 and created payload represented |
| TC-08 | P0 | PUT cart | 200 and updated payload represented |
| TC-09 | P1 | DELETE cart | 200 and delete response represented |
| TC-10 | P1 | Invalid product/cart ID | 404 or documented service error |
| TC-11 | P1 | Playwright API/UI hybrid | API product data and UI cart state agree |
| TC-12 | P1 | PyTest credential parameterization | Valid and invalid login outcomes match |
| TC-13 | P0 | JMeter load group | Requests complete; duration assertion observed |
| TC-14 | P0 | JMeter spike group | Spike traffic is recorded without plan errors |
| TC-15 | P0 | Staging/fact reconciliation | Counts match after batch load |
| TC-16 | P0 | Null/price/discount quality | No null email, nonpositive price or discount >50% |
| TC-17 | P0 | Duplicate order reference | Zero duplicate groups |
| TC-18 | P0 | Orphan customer reference | Zero orphan facts |
| TC-19 | P1 | Customer/product value outlier | Orders >20% above baseline are flagged |
| TC-20 | P2 | Repeated ETL batch | Idempotent fact count and customer keys |

## Entry/exit
Entry: prerequisites installed, demo endpoints reachable, Chrome/driver compatible. Exit: all P0 checks pass or each blocker is recorded with evidence; no unresolved data-quality violations. Capture browser and tool versions with execution evidence.
