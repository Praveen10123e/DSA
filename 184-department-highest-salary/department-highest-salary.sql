# Write your MySQL query statement below
SELECT d.name as Department,e.name as Employee, e.salary AS Salary
FROM (
    select *,
    dense_rank() over( 
        partition by departmentid
        orDER by salary desc
    ) as rnk
    from  Employee  
)e join department d on e.departmentid = d.id
where e.rnk=1;