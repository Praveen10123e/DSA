# Write your MySQL query statement below
select ep.name
from Employee e join Employee ep on ep.id = e.managerID
group by e.managerId
having count(e.managerId) >= 5