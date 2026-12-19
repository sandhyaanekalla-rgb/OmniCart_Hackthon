import sqlite3
from pathlib import Path
p=Path(__file__).with_name('retail_dwh.db')
checks={
'count mismatch':"SELECT (SELECT count(*) FROM staging_orders)!=(SELECT count(*) FROM fact_orders)",
'null customer email':"SELECT count(*) FROM staging_orders WHERE customer_email IS NULL OR trim(customer_email)=''",
'invalid price/discount':"SELECT count(*) FROM staging_orders WHERE unit_price<=0 OR discount<0 OR discount>0.5",
'duplicate order refs':"SELECT count(*) FROM (SELECT order_ref FROM fact_orders GROUP BY order_ref HAVING count(*)>1)",
'orphan customers':"SELECT count(*) FROM fact_orders f LEFT JOIN dim_customers d ON f.cust_id=d.cust_id WHERE d.cust_id IS NULL",
}
with sqlite3.connect(p) as c:
    failed=[]
    for name,sql in checks.items():
        n=c.execute(sql).fetchone()[0]; print(f'{name}: {n}');
        if n: failed.append(name)
    out=c.execute("SELECT f.order_ref,f.order_value,b.avg_value FROM fact_orders f JOIN (SELECT cust_id,product_id,AVG(order_value) avg_value FROM fact_orders GROUP BY cust_id,product_id) b USING(cust_id,product_id) WHERE f.order_value>b.avg_value*1.2").fetchall()
    print(f'value outliers (>20% above customer mean): {len(out)} {out}')
    if failed: raise SystemExit('FAILED checks: '+', '.join(failed))
print('ETL SQL validation: PASS')
