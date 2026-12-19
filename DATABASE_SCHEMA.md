# Database Schema

## ER model
```mermaid
erDiagram
  dim_customers ||--o{ fact_orders : owns
  staging_orders }o..o{ fact_orders : transforms
  dim_customers { INTEGER cust_id PK STRING customer_email UK STRING customer_name }
  staging_orders { INTEGER stage_id PK STRING order_ref STRING customer_email INTEGER product_id INTEGER quantity REAL unit_price REAL discount }
  fact_orders { INTEGER fact_id PK STRING order_ref FK INTEGER cust_id FK INTEGER product_id INTEGER quantity REAL unit_price REAL discount REAL order_value }
```

## SQLite DDL
```sql
CREATE TABLE IF NOT EXISTS staging_orders(stage_id INTEGER PRIMARY KEY, order_ref TEXT NOT NULL, customer_email TEXT NOT NULL, customer_name TEXT NOT NULL, product_id INTEGER NOT NULL, order_date TEXT NOT NULL, quantity INTEGER NOT NULL, unit_price REAL NOT NULL, discount REAL NOT NULL);
CREATE TABLE IF NOT EXISTS dim_customers(cust_id INTEGER PRIMARY KEY, customer_email TEXT NOT NULL UNIQUE, customer_name TEXT NOT NULL);
CREATE TABLE IF NOT EXISTS fact_orders(fact_id INTEGER PRIMARY KEY, order_ref TEXT NOT NULL UNIQUE, cust_id INTEGER NOT NULL REFERENCES dim_customers(cust_id), product_id INTEGER NOT NULL, order_date TEXT NOT NULL, quantity INTEGER NOT NULL CHECK(quantity > 0), unit_price REAL NOT NULL CHECK(unit_price > 0), discount REAL NOT NULL CHECK(discount BETWEEN 0 AND 0.5), order_value REAL NOT NULL);
CREATE INDEX IF NOT EXISTS idx_fact_customer ON fact_orders(cust_id);
CREATE INDEX IF NOT EXISTS idx_fact_date ON fact_orders(order_date);
```

Staging is truncated and reloaded for each sample batch. Dimension rows are upserted by email. Facts are replaced for the loaded batch. `order_value = quantity * unit_price * (1-discount)`.
