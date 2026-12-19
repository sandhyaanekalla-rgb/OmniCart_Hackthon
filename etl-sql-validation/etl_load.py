import csv
import sqlite3
from pathlib import Path

DB = Path(__file__).with_name('retail_dwh.db')
SOURCE = Path(__file__).with_name('sample_orders.csv')
DDL = """
CREATE TABLE IF NOT EXISTS staging_orders(stage_id INTEGER PRIMARY KEY, order_ref TEXT NOT NULL, customer_email TEXT NOT NULL, customer_name TEXT NOT NULL, product_id INTEGER NOT NULL, order_date TEXT NOT NULL, quantity INTEGER NOT NULL, unit_price REAL NOT NULL, discount REAL NOT NULL);
CREATE TABLE IF NOT EXISTS dim_customers(cust_id INTEGER PRIMARY KEY, customer_email TEXT NOT NULL UNIQUE, customer_name TEXT NOT NULL);
CREATE TABLE IF NOT EXISTS fact_orders(fact_id INTEGER PRIMARY KEY, order_ref TEXT NOT NULL UNIQUE, cust_id INTEGER NOT NULL REFERENCES dim_customers(cust_id), product_id INTEGER NOT NULL, order_date TEXT NOT NULL, quantity INTEGER NOT NULL CHECK(quantity>0), unit_price REAL NOT NULL CHECK(unit_price>0), discount REAL NOT NULL CHECK(discount BETWEEN 0 AND 0.5), order_value REAL NOT NULL);
CREATE INDEX IF NOT EXISTS idx_fact_customer ON fact_orders(cust_id);
CREATE INDEX IF NOT EXISTS idx_fact_date ON fact_orders(order_date);
"""

def main():
    with SOURCE.open(newline='', encoding='utf-8') as handle:
        rows = list(csv.DictReader(handle))
    if not rows:
        raise ValueError('Input CSV is empty')
    for row in rows:
        if not row['customer_email'].strip() or int(row['quantity']) <= 0 or float(row['unit_price']) <= 0 or not 0 <= float(row['discount']) <= 0.5:
            raise ValueError(f'Invalid source row: {row}')
    with sqlite3.connect(DB) as con:
        con.execute('PRAGMA foreign_keys=ON')
        con.executescript(DDL)
        con.execute('DELETE FROM staging_orders')
        con.executemany('INSERT INTO staging_orders(order_ref,customer_email,customer_name,product_id,order_date,quantity,unit_price,discount) VALUES(:order_ref,:customer_email,:customer_name,:product_id,:order_date,:quantity,:unit_price,:discount)', rows)
        for row in rows:
            con.execute('INSERT INTO dim_customers(customer_email,customer_name) VALUES(?,?) ON CONFLICT(customer_email) DO UPDATE SET customer_name=excluded.customer_name', (row['customer_email'], row['customer_name']))
        con.execute('DELETE FROM fact_orders WHERE order_ref IN (SELECT order_ref FROM staging_orders)')
        con.execute("""INSERT INTO fact_orders(order_ref,cust_id,product_id,order_date,quantity,unit_price,discount,order_value) SELECT s.order_ref,d.cust_id,s.product_id,s.order_date,s.quantity,s.unit_price,s.discount,s.quantity*s.unit_price*(1-s.discount) FROM staging_orders s JOIN dim_customers d USING(customer_email)""")
        staging = con.execute('SELECT COUNT(*) FROM staging_orders').fetchone()[0]
        facts = con.execute('SELECT COUNT(*) FROM fact_orders').fetchone()[0]
        customers = con.execute('SELECT COUNT(*) FROM dim_customers').fetchone()[0]
        print(f'ETL loaded staging={staging} facts={facts} customers={customers}')

if __name__ == '__main__':
    main()
