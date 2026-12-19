# Application and Pipeline Flow

## Customer journey
```mermaid
flowchart TD
 A[Open store] --> B[Login]
 B -->|valid| C[Inventory]
 B -->|invalid| X[Show validation error]
 C --> D[Sort price low to high]
 D --> E[Add two products]
 E --> F[Cart]
 F --> G[Checkout information]
 G --> H[Overview]
 H --> I[Verify subtotal + tax = total]
 I --> J[Place order]
```

## API and ETL
```mermaid
flowchart LR
 A[CSV / JSON source] --> B[staging_orders]
 B --> C{Quality checks}
 C -->|valid| D[dim_customers upsert]
 D --> E[fact_orders]
 C -->|invalid| F[Fail batch]
```

## CI flow
```mermaid
flowchart TD
 A[Checkout] --> B[Build Java]
 B --> C[Java UI and API tests]
 C --> D[Playwright and PyTest]
 D --> E[JMeter]
 E --> F[ETL and SQL checks]
 F --> G[Archive reports]
```

## State transitions
Cart: empty → populated → checkout → overview → completed. Login: anonymous → authenticated or rejected. ETL: extracted → staged → validated → dimension-resolved → fact-loaded; any failed quality gate aborts the transaction.
