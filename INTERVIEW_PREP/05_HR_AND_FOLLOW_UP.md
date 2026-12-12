# Common HR and Technical Follow-up Questions

This document covers common HR questions, behavioral questions, and deep technical follow-up questions that interviewers will ask regarding the Employee Management System.

---

## Part 1: HR & Behavioral Questions

### 1. "What was the most challenging part of building this project?"
**How to answer:** Focus on a technical challenge that shows growth and problem-solving, rather than a basic syntax error.
*   **Example Answer:** "The most challenging part was implementing the Soft Delete mechanism correctly across the entire application. Initially, when I marked a Department as deleted, the Employees in that department were still visible on the UI, but their department data was broken. I had to go back and update the JPA Queries (e.g., using `findByDeletedFalse`) and ensure that my service layer handled relationships correctly so that deleting a department either gracefully cascaded the soft-delete or prevented the deletion if active employees were attached. It taught me a lot about data integrity."

### 2. "If you had another month to work on this, what features would you add?"
**How to answer:** Show that you understand enterprise requirements and system scalability.
*   **Example Answer:** "I would add three things:
    1. **REST APIs with JWT Authentication:** I would decouple the frontend by creating stateless REST APIs secured by JSON Web Tokens, allowing a mobile app or React frontend to consume the data.
    2. **Audit Logging:** I would implement Hibernate Envers or Spring Data JPA Auditing to track exactly *who* changed an employee's salary and *when*.
    3. **File Uploads:** I would integrate AWS S3 or local file storage to allow uploading employee profile pictures and PDF resumes."

### 3. "Tell me about a time you made a mistake in this project and how you fixed it."
**How to answer:** Own the mistake, explain the debugging process, and explain the fix.
*   **Example Answer:** "Initially, I was passing the `Employee` database entity directly to the Thymeleaf views and binding form submissions directly to the entity. I realized this was a security risk (Mass Assignment vulnerability), as a user could theoretically inject an `id` or `deleted` flag into the HTML form and overwrite data. I fixed this by completely refactoring the application to use Data Transfer Objects (DTOs). It took extra time to map the fields back and forth, but it made the application significantly more secure."

### 4. "How did you handle security in this application?"
**How to answer:** Be specific about the tools and the methodology.
*   **Example Answer:** "I used Spring Security for form login and role checks. Anyone can open the registration page, but the service assigns only employee access to new accounts. Employees can view the directory. Only administrators can modify records. The server checks permissions even if a request comes directly from an API client."

---

## Part 2: Technical Follow-up Questions

### 1. "What happens if your MySQL database goes down? How does your application handle it?"
*   **Answer:** "Currently, the application would throw a `DataAccessResourceFailureException` which would be caught by my `@ControllerAdvice` global exception handler, returning a graceful 500 Error page to the user instead of a stack trace. In a production environment, I would mitigate this by implementing database replication (Primary/Replica) and configuring Spring Boot's HikariCP connection pool to manage connection timeouts gracefully."

### 2. "How would you scale this application if the company grew to 100,000 employees?"
*   **Answer:** "On the database side, I would ensure proper indexing on frequently searched columns like `email` and `lastName`. I would also implement server-side pagination for all list views (using Spring Data `Pageable`) so we don't load 100,000 records into memory. On the application side, since Spring Boot is stateless (if we move away from server-side sessions to JWT), we could horizontally scale by running multiple instances of the application behind a Load Balancer."

### 3. "Why did you use `@ControllerAdvice`? Couldn't you just use try-catch blocks everywhere?"
*   **Answer:** "Using try-catch blocks in every controller method violates the DRY (Don't Repeat Yourself) principle and clutters the business logic. `@ControllerAdvice` acts as an interceptor. It catches exceptions thrown anywhere in the application and handles them in one centralized place, ensuring a consistent error response format across the entire application."

### 4. "I see you used `@Autowired` for your services. Did you use Field Injection or Constructor Injection, and why?"
*   **Answer:** "I used Constructor Injection. Field injection (putting `@Autowired` directly on the variable) is generally discouraged because it makes it impossible to create the class without a Spring container, making unit testing difficult. Constructor injection ensures that the class cannot be instantiated without its required dependencies, making the code safer and easier to test with mocking frameworks like Mockito."

### 5. "Explain how the application boots up. What happens when you run `main()`?"
*   **Answer:** "When `SpringApplication.run()` is called, Spring Boot starts up an embedded Tomcat server (by default). It then performs component scanning starting from the package where the main class resides, finding all `@Controller`, `@Service`, and `@Repository` classes. It instantiates these classes as Singletons and injects their dependencies. Simultaneously, Spring Boot Auto-Configuration looks at the classpath (e.g., seeing MySQL driver and Spring Data) and automatically configures the `DataSource` and `EntityManager`."
