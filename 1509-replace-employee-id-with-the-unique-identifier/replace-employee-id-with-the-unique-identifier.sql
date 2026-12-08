# Write your MySQL query statement below
select e.unique_id,ep.name from  Employees ep left join EmployeeUNI e on e.id = ep.id;