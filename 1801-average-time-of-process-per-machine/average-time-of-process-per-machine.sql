# Write your MySQL query statement below
select a.machine_id,round((sum(a.timestamp) - (
    select sum(ab.timestamp) from Activity ab
    where ab.activity_type = 'start'
    and a.machine_id = ab.machine_id
)) / count(*),3) as processing_time 
from Activity a
where a.activity_type = 'end' 
group by a.machine_id;





