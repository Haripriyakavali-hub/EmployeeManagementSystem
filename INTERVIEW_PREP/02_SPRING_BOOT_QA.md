# Spring Boot Interview Questions (100 Rapid-Fire Q&A)

This document contains 100 Spring Boot and Spring framework questions, categorized and tailored for the EMS project.

---

### Part 1: Core Spring & Spring Boot (1-25)
1. **What is Spring Boot?** An extension of the Spring framework that eliminates boilerplate configuration to rapidly build production-ready applications.
2. **Spring vs Spring Boot?** Spring requires manual configuration (XML/Java config). Spring Boot provides auto-configuration and embedded servers.
3. **What is Auto-Configuration?** Spring Boot guesses and configures beans you likely need based on jar dependencies on the classpath.
4. **What is `@SpringBootApplication`?** A composite annotation that combines `@Configuration`, `@EnableAutoConfiguration`, and `@ComponentScan`.
5. **What is Dependency Injection (DI)?** A design pattern where objects receive their dependencies from an external framework (Spring IoC container) rather than creating them.
6. **What is Inversion of Control (IoC)?** The principle where the framework controls the flow of the application and lifecycle of objects, rather than the developer's code.
7. **What is a Spring Bean?** An object that is instantiated, assembled, and managed by the Spring IoC container.
8. **What are the Bean Scopes?** Singleton (default), Prototype, Request, Session, Application, and WebSocket.
9. **Singleton vs Prototype?** Singleton: One instance per IoC container. Prototype: A new instance is created every time it's requested.
10. **What is Component Scanning?** Spring automatically scans packages for classes annotated with `@Component` (or its stereotypes) to register them as beans.
11. **Difference between `@Component`, `@Service`, `@Repository`, `@Controller`?** They are all stereotypes of `@Component`. They provide semantic meaning. `@Repository` also translates database exceptions.
12. **How to inject dependencies?** Constructor injection, Setter injection, or Field injection (using `@Autowired`).
13. **Why is Constructor Injection preferred?** It ensures immutable dependencies and makes unit testing easier without needing a Spring container.
14. **What does `@Autowired` do?** Tells Spring to resolve and inject a collaborating bean into the specified field, constructor, or method.
15. **What if multiple beans of the same type exist?** Use `@Qualifier("beanName")` along with `@Autowired` to specify which one to inject.
16. **What is `@Primary`?** Gives preference to a specific bean when multiple beans of the same type exist and no `@Qualifier` is used.
17. **What is `application.properties`?** The central configuration file for Spring Boot (can also use `application.yml`).
18. **How do you read a value from properties?** Using the `@Value("${property.name}")` annotation.
19. **What are Starter Dependencies?** Aggregated dependencies that simplify Maven/Gradle configuration (e.g., `spring-boot-starter-web`).
20. **What is the default embedded server?** Tomcat (runs on port 8080 by default).
21. **How to change the embedded server?** Exclude Tomcat from `spring-boot-starter-web` and include `spring-boot-starter-undertow` or Jetty.
22. **What is Spring Boot Actuator?** Provides production-ready features like health checks, metrics, and environment info via HTTP endpoints.
23. **What is Spring DevTools?** A module providing rapid application development features like automatic restarts and live reload.
24. **How does Spring Boot know where to start scanning?** It starts from the package containing the class with `@SpringBootApplication` and scans downwards.
25. **What is CommandLineRunner?** An interface used to execute code immediately after the Spring Boot application starts.

### Part 2: Spring MVC & Web (26-50)
26. **What is Spring MVC?** The web framework built on the Servlet API providing Model-View-Controller architecture.
27. **What is the DispatcherServlet?** The Front Controller in Spring MVC that intercepts all requests and routes them to the appropriate handler.
28. **Difference between `@Controller` and `@RestController`?** `@RestController` is a convenience annotation combining `@Controller` and `@ResponseBody`.
29. **What does `@ResponseBody` do?** Tells Spring to serialize the return value directly into the HTTP response body (e.g., as JSON) rather than resolving a view template.
30. **How did you render HTML in your project?** Using `@Controller` and returning a string that Thymeleaf resolves to an HTML template in `src/main/resources/templates`.
31. **What is `@RequestMapping`?** Maps HTTP requests to handler methods of MVC and REST controllers.
32. **`@GetMapping` vs `@PostMapping`?** Shortcuts for `@RequestMapping(method = RequestMethod.GET)` and `POST`.
33. **What is `@PathVariable`?** Extracts values from the URI path (e.g., `/employees/{id}`).
34. **What is `@RequestParam`?** Extracts query parameters from the URL (e.g., `/employees?page=1`).
35. **What is `@RequestBody`?** Binds the HTTP request body to a domain object (typically used in REST APIs for JSON payloads).
36. **What is a DTO?** Data Transfer Object. Used to pass data between the client and server without exposing internal database entities.
37. **How do you validate form data?** By using standard JSR-380 annotations like `@NotBlank` or `@Min` on the DTO, and placing `@Valid` in the controller parameter.
38. **What is `BindingResult`?** An object that holds the results of the validation and any errors that may have occurred.
39. **What is Global Exception Handling?** Catching exceptions across all controllers in one place.
40. **How do you implement it?** Using the `@ControllerAdvice` annotation on a class and `@ExceptionHandler` on its methods.
41. **What is Thymeleaf?** A modern server-side Java template engine for web environments.
42. **Why Thymeleaf over JSP?** Thymeleaf templates are natural HTML that can be previewed in a browser without a server.
43. **How do you pass data from Controller to View?** By adding attributes to the `Model` or `ModelAndView` object.
44. **What is `RedirectAttributes`?** Used to pass flash attributes (like success messages) that survive a redirect.
45. **What is a Flash Attribute?** Data stored temporarily in the session to be available after a redirect, then immediately removed.
46. **What is CORS?** Cross-Origin Resource Sharing. A security mechanism that restricts resources requested from another domain.
47. **How to configure CORS in Spring?** Using `@CrossOrigin` on controllers or globally via `WebMvcConfigurer`.
48. **What HTTP status code is a validation failure?** 400 Bad Request.
49. **What is a Filter?** A Servlet component that intercepts requests and responses before they reach the DispatcherServlet.
50. **What is an Interceptor?** A Spring MVC concept similar to Filters but interacts with the Handler and allows access to the Spring context.

### Part 3: Spring Data JPA (51-75)
51. **What is Spring Data JPA?** An abstraction over JPA that reduces boilerplate code required to implement data access layers.
52. **What is `JpaRepository`?** An interface that provides standard CRUD, sorting, and pagination operations out of the box.
53. **Difference between `CrudRepository` and `JpaRepository`?** `JpaRepository` extends `PagingAndSortingRepository` (which extends `CrudRepository`) and adds JPA-specific methods like `flush()`.
54. **What are Query Methods?** Spring Data automatically implements queries based on method names (e.g., `findByEmail`).
55. **How do you write a custom query?** Using the `@Query` annotation with JPQL or native SQL.
56. **What is `@Transactional`?** Defines the scope of a single database transaction. If an exception occurs, the transaction is rolled back.
57. **Where should `@Transactional` be placed?** Typically on the Service layer methods.
58. **Does `@Transactional` roll back on checked exceptions?** No, by default it only rolls back on unchecked (Runtime) exceptions.
59. **How to roll back on checked exceptions?** `@Transactional(rollbackFor = Exception.class)`.
60. **What is Transaction Propagation?** Defines how transactions relate to each other (e.g., `REQUIRED`, `REQUIRES_NEW`).
61. **What is `REQUIRED` propagation?** (Default). Joins the active transaction if one exists; otherwise, creates a new one.
62. **What is `REQUIRES_NEW`?** Always creates a new transaction, suspending the current one if it exists.
63. **How do you implement Pagination?** By passing a `Pageable` object (created via `PageRequest.of(page, size)`) to a repository method.
64. **What is the return type for Pagination?** A `Page<T>` object which contains the data list, total elements, and total pages.
65. **What is Auditing in Spring Data?** Automatically populating standard fields like `createdAt`, `updatedAt`, `createdBy`.
66. **How to enable Auditing?** Add `@EnableJpaAuditing` to a config class and `@EntityListeners(AuditingEntityListener.class)` to the entity.
67. **What is `@Modifying`?** Used alongside `@Query` to tell Spring Data that the query executes an UPDATE or DELETE, not a SELECT.
68. **What happens if you forget `@Modifying` on an update query?** Spring Data will throw an `InvalidDataAccessApiUsageException`.
69. **How do you view SQL queries in the console?** Set `spring.jpa.show-sql=true` in properties.
70. **What is HikariCP?** The default, highly performant JDBC connection pool used by Spring Boot.
71. **What is an Entity Graph?** A JPA feature used to override lazy/eager loading strategies at runtime to prevent the N+1 problem.
72. **What is a Projection?** A way to fetch only specific columns from the database instead of the entire entity.
73. **Can interfaces be used as Projections?** Yes, Spring Data can map results directly to a defined interface with getter methods.
74. **What is `@EnableTransactionManagement`?** Enables Spring's annotation-driven transaction management capability (Auto-configured in Spring Boot).
75. **How does Spring integrate with Hibernate?** Through the `LocalContainerEntityManagerFactoryBean`.

### Part 4: Spring Security & General (76-100)
76. **What is Spring Security?** A framework that provides authentication, authorization, and protection against common attacks.
77. **What is Authentication?** Verifying *who* the user is (e.g., verifying username and password).
78. **What is Authorization?** Verifying *what* the user is allowed to do (e.g., checking roles/permissions).
79. **What is `SecurityFilterChain`?** The core component in Spring Security 6+ used to configure HTTP security rules.
80. **What is `UserDetailsService`?** A core interface that loads user-specific data during authentication.
81. **What is `PasswordEncoder`?** Spring Security uses it to hash passwords and verify a login against a stored hash. In this project, the first two users receive BCrypt hashes derived from `INITIAL_ADMIN_PASSWORD` and `INITIAL_EMPLOYEE_PASSWORD`. The runner checks for an empty users table so a restart cannot reset an existing password.
82. **Why use BCrypt?** It incorporates a salt and is computationally slow, making it highly resistant to brute-force and rainbow table attacks.
83. **How do you restrict access to a URL?** Using `.requestMatchers("/admin/**").hasRole("ADMIN")` in the security config.
84. **What is `@PreAuthorize`?** Method-level security to evaluate an expression before a method is invoked.
85. **What is CSRF?** Cross-Site Request Forgery. An attack where a malicious site tricks a user's browser into performing unwanted actions.
86. **How does Spring Security prevent CSRF?** By requiring a synchronizer token for all state-changing requests (POST, PUT, DELETE). Enabled by default.
87. **How does Thymeleaf work with CSRF?** It automatically injects the CSRF token as a hidden field in forms.
88. **What is a Principal?** The currently logged-in user object within the security context.
89. **How do you access the logged-in user in a controller?** By adding `Principal principal` to the method arguments, or using `SecurityContextHolder.getContext().getAuthentication()`.
90. **Difference between Role and Authority?** An authority is a granular permission (e.g., `READ_EMPLOYEE`). A role is a group of authorities (usually prefixed with `ROLE_`, e.g., `ROLE_ADMIN`).
91. **What is Spring Boot Profiles?** A way to segregate parts of your application configuration and make it available only in certain environments (e.g., `dev`, `prod`).
92. **How to set the active profile?** Via application properties (`spring.profiles.active=prod`) or command-line args.
93. **What is a BeanPostProcessor?** An interface allowing custom modification of new bean instances created by the IoC container.
94. **What is Swagger/OpenAPI?** A tool used to automatically generate interactive documentation for RESTful APIs. (Integrated via `springdoc-openapi`).
95. **How do you test a Spring Boot application?** Using `@SpringBootTest` for integration tests, or `@WebMvcTest`/`@DataJpaTest` for sliced testing.
96. **What is Mockito?** A mocking framework used in unit tests to simulate the behavior of dependencies (e.g., mocking a Service in a Controller test).
97. **What does `@MockBean` do?** Adds a mock to the Spring ApplicationContext, replacing any existing bean of the same type.
98. **How does Spring handle scheduling?** Using the `@Scheduled` annotation combined with `@EnableScheduling`.
99. **What is the difference between Spring and Java EE (Jakarta EE)?** Spring is a lightweight, dependency-injection based framework. Jakarta EE is a heavier, standardized enterprise specification. Spring often uses Jakarta EE specifications (like JPA and Servlets) under the hood.
100. **Why are you proud of this project?** Because it demonstrates a complete, secure, full-stack understanding of the Spring ecosystem, implementing real-world requirements like Soft Deletion, DTOs, and RBAC security.
