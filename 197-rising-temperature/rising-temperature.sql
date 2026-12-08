# Write your MySQL query statement below
select id from (
    select id, temperature,recordDate,
    LAG(temperature) over (order by recordDate) as prev,
    LAG(recordDate) over (order by recordDate) as prevd

    from weather
) as w 
where temperature > prev
and datediff(recordDate,prevd)=1;