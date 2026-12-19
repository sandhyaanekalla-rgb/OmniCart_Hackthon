# UI/UX Specification

## Visual direction
Classic editorial enterprise interface: ivory `#FAF9F6` canvas, white content surfaces, ink `#1A1A1A`, navy `#1B365D` for restrained emphasis, slate `#334155`, and hairline `#D4D4D4` borders. No gradients, glass effects, glowing outlines, decorative emoji, or floating pill treatments.

## Typography
All primary UI text, headings, tables and report bodies use `font-family: "Times New Roman", Times, serif;`. Monospace is reserved for code, SQL and terminal output: `"Courier New", Courier, monospace`.

## Layout and components
Use a 1120px maximum content width, 32px desktop outer spacing, a clear page title, compact breadcrumb, left-aligned form labels, visible keyboard focus, and tabular alignment for prices and test results. Borders are 1px solid `#D4D4D4`; corner radius is 2px. Tables use semantic headers, right-aligned numeric columns and alternating row shading only when needed for scanning.

## Wireframes
```text
OMNICART / QUALITY ENGINEERING                         RUN: 2026-xx-xx
---------------------------------------------------------------------
Overview     UI suites     API     Performance     Warehouse
---------------------------------------------------------------------
EXECUTION SUMMARY
Module                 Result       Passed   Failed   Report
Selenium + BDD         Pending      --       --       target/...
REST Assured           Pending      --       --       target/...
Playwright             Pending      --       --       playwright-report/
PyTest                 Pending      --       --       reports/
JMeter                 Pending      --       --       html-report/
ETL                    Pending      --       --       retail_dwh.db
---------------------------------------------------------------------
```

## Accessibility
Maintain semantic landmarks, explicit form labels, adequate contrast, keyboard navigation, meaningful error text and non-color-only status indicators. Responsive tables may scroll horizontally on narrow screens.
