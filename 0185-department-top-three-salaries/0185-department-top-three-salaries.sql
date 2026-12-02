SELECT d.name AS Department,
       e.name AS Employee,
       e.salary AS Salary
FROM Employee e
JOIN Department d
    ON e.departmentId = d.id
WHERE 3 > (
    SELECT COUNT(DISTINCT ee.salary)
    FROM Employee ee
    WHERE ee.departmentId = e.departmentId
      AND ee.salary > e.salary
);