# MySQL Interview Questions (20 Questions & Answers)

This document covers 20 essential MySQL interview questions, specifically tailored to the concepts used in the Employee Management System.

---

### Basic Concepts
**1. What is MySQL, and why did you choose it for this project?**
MySQL is an open-source Relational Database Management System (RDBMS). I chose it because employee and department data is highly structured and relational. MySQL guarantees ACID properties, ensuring data integrity for critical HR records.

**2. What are ACID properties?**
Atomicity (all parts of a transaction succeed, or none do), Consistency (data is valid according to defined rules), Isolation (concurrent transactions don't interfere), and Durability (committed data is saved permanently even after a crash).

**3. What is a Primary Key?**
A column (or set of columns) that uniquely identifies each row in a table. In this project, `id` (BigInt) is the primary key for both the `EMPLOYEE` and `DEPARTMENT` tables.

**4. What is a Foreign Key?**
A field in one table that uniquely identifies a row of another table. In the `EMPLOYEE` table, `department_id` is a foreign key linking to the `id` of the `DEPARTMENT` table.

**5. What is the difference between DDL and DML?**
DDL (Data Definition Language) commands define the schema (e.g., CREATE, ALTER, DROP). DML (Data Manipulation Language) commands manipulate data (e.g., INSERT, UPDATE, DELETE).

### Queries and Joins
**6. Write a query to fetch all active employees in the IT department.**
`SELECT e.* FROM employee e JOIN department d ON e.department_id = d.id WHERE d.name = 'IT' AND e.status = 'ACTIVE' AND e.deleted = false;`

**7. What are the different types of Joins in MySQL?**
INNER JOIN (returns records with matching values in both tables), LEFT JOIN (returns all records from the left table and matched records from the right), RIGHT JOIN (returns all from the right and matched from the left), and CROSS JOIN (Cartesian product).

**8. What is the difference between WHERE and HAVING?**
`WHERE` filters rows before any grouping occurs. `HAVING` filters aggregated data after a `GROUP BY` clause has been applied.

**9. Write a query to find the department with the highest average salary.**
`SELECT department_id, AVG(salary) as avg_sal FROM employee GROUP BY department_id ORDER BY avg_sal DESC LIMIT 1;`

**10. What does the `LIMIT` clause do?**
It constrains the number of rows returned by the query, which is crucial for implementing pagination (e.g., `LIMIT 10 OFFSET 20`).

### Performance and Optimization
**11. What is an Index in MySQL?**
An index is a data structure (usually a B-Tree) that improves the speed of data retrieval operations on a database table at the cost of slower writes and more storage space.

**12. If searching for an employee by email is slow, how would you fix it?**
I would create an index on the email column: `CREATE INDEX idx_employee_email ON employee(email);`.

**13. What is a Unique Constraint?**
It ensures that all values in a column are distinct. In this project, the `email` column in the `EMPLOYEE` table should ideally have a unique constraint to prevent duplicate accounts.

**14. What is the N+1 Query Problem?**
It occurs when the code executes 1 query to retrieve a list of records, and then N additional queries to retrieve related data for each record. In MySQL/JPA, this happens with Lazy loading if not handled with JOIN FETCH.

### Advanced Concepts
**15. Explain Database Normalization.**
It is the process of organizing data to minimize redundancy. For example, instead of storing the department name in every employee record (which violates 2NF/3NF), we store a `department_id` foreign key.

**16. What is a Transaction in MySQL?**
A sequential group of database manipulation operations performed as if it were a single work unit. If any operation fails, the transaction is rolled back (undone).

**17. What is a View in MySQL?**
A virtual table based on the result-set of an SQL statement. It doesn't store data itself but displays data stored in other tables.

**18. How did you handle soft deletion in the database?**
Instead of executing a `DELETE FROM employee` command, the system executes an `UPDATE employee SET deleted = 1`. All subsequent `SELECT` queries include a `WHERE deleted = 0` clause.

**19. What is a Stored Procedure?**
A prepared SQL code that you can save so the code can be reused over and over again. It executes on the database server.

**20. What is the difference between TRUNCATE, DELETE, and DROP?**
- `DELETE` removes rows one by one (DML) and can be rolled back.
- `TRUNCATE` empties a table completely (DDL) and is faster but cannot be rolled back easily.
- `DROP` completely destroys the table structure and data (DDL).
