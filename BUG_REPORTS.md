# Bug Reports

## Jira-style seven-field template
1. **Summary**
2. **Environment**
3. **Preconditions**
4. **Steps to reproduce**
5. **Expected result**
6. **Actual result**
7. **Severity / Priority / Evidence**

## Illustrative defect tickets (examples only; not confirmed defects in the target systems)

### OMNI-101 — Cart badge does not refresh after adding an item
- **Environment:** Chrome desktop, demo storefront build under test.
- **Preconditions:** User is authenticated and inventory is displayed.
- **Steps:** Add one inventory item; inspect header cart badge.
- **Expected:** Badge increments to 1.
- **Actual:** Badge remains 0 until page refresh (hypothetical reproduction).
- **Severity / Priority / Evidence:** Major / P1 / Attach screenshot and browser console log if reproduced.

### OMNI-102 — Checkout total differs from subtotal plus tax
- **Environment:** Chrome desktop, checkout overview.
- **Preconditions:** Two products are in cart.
- **Steps:** Continue to overview; calculate displayed subtotal + tax.
- **Expected:** Sum equals displayed total.
- **Actual:** Total differs by a rounding amount (hypothetical reproduction).
- **Severity / Priority / Evidence:** Major / P0 / Attach checkout screenshot and captured values.

### OMNI-103 — Duplicate order reference accepted by warehouse load
- **Environment:** SQLite ETL validation.
- **Preconditions:** Input CSV contains repeated order_ref.
- **Steps:** Run ETL load with duplicate rows.
- **Expected:** Batch rejects duplicate reference or reports a clear quality failure.
- **Actual:** Duplicate fact row is accepted (hypothetical reproduction).
- **Severity / Priority / Evidence:** Critical / P0 / Attach CSV, database query and ETL log.

## Defect life cycle
New → Triaged → Assigned → In Progress → Fixed → Ready for QA → Verified → Closed. If verification fails: Reopened → In Progress. Rejected/duplicate/deferred outcomes require rationale and owner.
