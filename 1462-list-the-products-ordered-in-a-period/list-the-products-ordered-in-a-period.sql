# Write your MySQL query statement below

SELECT product_name, SUM(unit) as unit
from products INNER JOIN orders USING(product_id)
where month(order_date)=2 and year(order_date)=2020
GROUP BY product_name
HAVING unit>=100
