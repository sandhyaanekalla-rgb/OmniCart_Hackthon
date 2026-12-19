SELECT 'COUNT_MISMATCH' AS check_name,(SELECT COUNT(*) FROM staging_orders) AS staging_cnt,(SELECT COUNT(*) FROM fact_orders) AS fact_cnt WHERE (SELECT COUNT(*) FROM staging_orders)!=(SELECT COUNT(*) FROM fact_orders);
SELECT 'NULL_CUSTOMER_EMAIL' AS check_name,stage_id FROM staging_orders WHERE customer_email IS NULL OR trim(customer_email)='';
SELECT 'INVALID_PRICE_OR_DISCOUNT' AS check_name,stage_id FROM staging_orders WHERE unit_price<=0 OR discount>0.5 OR discount<0;
SELECT 'DUPLICATE_ORDER_REF' AS check_name,order_ref,COUNT(*) AS dup_count FROM fact_orders GROUP BY order_ref HAVING COUNT(*)>1;
SELECT 'ORPHAN_CUSTOMER' AS check_name,f.fact_id FROM fact_orders f LEFT JOIN dim_customers d ON f.cust_id=d.cust_id WHERE d.cust_id IS NULL;
WITH baseline AS (SELECT cust_id,product_id,AVG(order_value) avg_value FROM fact_orders GROUP BY cust_id,product_id) SELECT 'VALUE_OUTLIER' AS check_name,f.order_ref,f.order_value,b.avg_value FROM fact_orders f JOIN baseline b USING(cust_id,product_id) WHERE f.order_value>b.avg_value*1.2;
