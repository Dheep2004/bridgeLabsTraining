USE studentdb;

CREATE TABLE Employees (
emp_id INT PRIMARY KEY,
name VARCHAR(50) NOT NULL,
department VARCHAR(50),
salary INT,
age INT,
city VARCHAR(50),
manager_id INT,
joining_date DATE
);

INSERT INTO Employee
(emp_id, name, department, salary, age, city, manager_id, joining_date)
VALUES
(101,'Rahul','IT',60000,25,'Pune',201,'2023-01-15'),
(102,'Dheepha','IT',70000,23,'Delhi',204,'2024-04-17'),
(103,'Aman','Finance',55000,30,'Delhi',203,'2021-09-20'),
(104,'Sneha','IT',70000,27,'Bangalore',201,'2020-03-18'),
(105,'Karan','Sales',48000,26,'Pune',204,'2023-04-05'),
(106,'Neha','Marketing',52000,29,'Chandigarh',205,'2022-08-12'),
(107,'Arjun','HR',43000,24,'Jaipur',202,'2023-05-22'),
(108,'Simran','Finance',68000,31,'Ludhiana',203,'2021-11-11'),
(109,'Vikas','Sales',51000,27,'Delhi',204,'2022-02-17'),
(110,'Anjali','IT',75000,29,'Mumbai',201,'2020-09-30');
SELECT * FROM Employee
WHERE age BETWEEN 25 AND 30;

SELECT * FROM Employee
WHERE name LIKE 'A%';

SELECT * FROM Employee
WHERE salary IS NULL;

SELECT * FROM Employee
ORDER BY salary ASC;

SELECT * FROM Employee
ORDER BY salary DESC;

SELECT * FROM Employee
LIMIT 5;

SELECT MAX(salary) AS Highest_Salary
FROM Employee;

SELECT MAX(salary) AS Second_Highest_Salary
FROM Employee
WHERE salary < (
    SELECT MAX(salary)
    FROM Employee
);

SELECT AVG(salary) AS Average_Salary
FROM Employee;

SELECT * FROM Employee;

SELECT * FROM Employee
WHERE salary > 50000;

SELECT name
FROM Employee;

SELECT * FROM Employee
WHERE city = 'Pune';

CREATE TABLE department (
    dept_id INT PRIMARY KEY,
    dept_name VARCHAR(50)
);
INSERT INTO Department VALUES
(201, 'IT'),
(202, 'HR'),
(203, 'Finance'),
(204, 'Sales'),
(205, 'Marketing');

SELECT e.name, d.dept_name
FROM Employee e
INNER JOIN Department d
ON e.manager_id = d.dept_id;
