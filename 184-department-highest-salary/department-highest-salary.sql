# Write your MySQL query statement below
Select Department, Employee, Salary
From (
    Select d.name As Department, e.name As Employee, e.salary As Salary,
    DENSE_RANK() Over(
        Partition By d.id
        Order by e.salary Desc
    )  rnk

    From Employee e
    Inner Join Department d
    On e.departmentId = d.id
) As temp
where rnk = 1;
