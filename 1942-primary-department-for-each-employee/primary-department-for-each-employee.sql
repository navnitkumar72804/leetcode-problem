# Write your MySQL query statement below
SELECT distinct Employee_id,department_id
FROM Employee
WHERE Employee_id IN(
    SELECT employee_id
    FROM Employee
    GROUP BY employee_id
    HAVING COUNT(*)=1
) OR primary_flag='Y'
order by employee_id