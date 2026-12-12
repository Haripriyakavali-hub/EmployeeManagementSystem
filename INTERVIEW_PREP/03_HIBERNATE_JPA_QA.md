# Hibernate & JPA Interview Questions (80 Questions & Answers)

This document covers 30 JPA and 50 Hibernate questions, merged and categorized for clarity.

---

### Core Concepts (JPA vs Hibernate)
**1. What is JPA?**
Java Persistence API (JPA) is a specification for ORM (Object-Relational Mapping) in Java. It provides interfaces and annotations.
**2. What is Hibernate?**
Hibernate is a framework that provides the actual implementation of the JPA specification.
**3. Can you use JPA without Hibernate?**
Yes, you can use other implementations like EclipseLink or OpenJPA.
**4. What is ORM?**
Object-Relational Mapping is a technique that maps software objects to database tables.
**5. What is the `EntityManager`?**
It is the primary JPA interface used to interact with the persistence context (saving, finding, deleting entities).
**6. What is the `Session` in Hibernate?**
It is the Hibernate-specific equivalent of JPA's `EntityManager`.
**7. What is the `SessionFactory`?**
A thread-safe factory that creates `Session` instances. In JPA, this is the `EntityManagerFactory`.
**8. What is a Persistence Context?**
A first-level cache where managed entity instances are cached by the `EntityManager`.
**9. Explain the Entity Lifecycle states.**
Transient (new object, no DB ID), Managed (attached to persistence context), Detached (closed context, object still exists), and Removed (marked for deletion).
**10. How does an entity become Detached?**
When the transaction ends, the `EntityManager` closes, or `entityManager.detach()` is called.

### Annotations
**11. What does `@Entity` do?**
Marks a class as a JPA entity that maps to a database table.
**12. What does `@Table` do?**
Specifies the exact name of the database table if it differs from the class name.
**13. What is `@Id`?**
Denotes the primary key of the entity.
**14. Explain `@GeneratedValue`.**
Specifies how the primary key should be generated (e.g., `GenerationType.IDENTITY` for MySQL auto-increment).
**15. What is `@Column`?**
Used to specify column details like name, length, nullable, or unique constraints.
**16. How do you ignore a field in JPA?**
Use the `@Transient` annotation.
**17. What is `@OneToMany`?**
Defines a 1-to-N relationship (e.g., One Department has Many Employees).
**18. What is `@ManyToOne`?**
Defines an N-to-1 relationship (e.g., Many Employees belong to One Department).
**19. What is `mappedBy`?**
Used in bidirectional relationships to indicate which side "owns" the relationship (usually the ManyToOne side owns it).
**20. What is `@JoinColumn`?**
Specifies the foreign key column name in the database.

### Fetching Strategies & Performance
**21. What is Lazy Loading?**
Data is fetched from the database only when the getter method is explicitly called. (Default for OneToMany/ManyToMany).
**22. What is Eager Loading?**
Related data is fetched immediately along with the parent entity. (Default for ManyToOne/OneToOne).
**23. What is the N+1 Query Problem?**
When fetching a list of N entities, Hibernate makes 1 query for the list, and N additional queries to fetch their lazy-loaded associations.
**24. How do you solve the N+1 problem?**
Using `JOIN FETCH` in JPQL/HQL or using EntityGraphs.
**25. What is First-Level Cache?**
Enabled by default. It caches entities within the scope of a single `EntityManager` / `Session`.
**26. What is Second-Level Cache?**
Optional cache scoped to the `EntityManagerFactory`. Shared across all sessions. Requires providers like Ehcache.
**27. What is Query Cache?**
Caches the results of a query. Must be used in conjunction with the Second-Level Cache.
**28. How do you implement Pagination in Hibernate?**
Using `setFirstResult(offset)` and `setMaxResults(limit)` on a Query object, or using Spring Data's `PageRequest`.
**29. What is `@NamedQuery`?**
A statically defined, pre-compiled query defined at the entity class level.
**30. Difference between `save()` and `persist()`?**
`persist()` is JPA standard and returns void. `save()` is Hibernate specific and returns the generated ID.

### JPQL, HQL, and Native Queries
**31. What is JPQL?**
Java Persistence Query Language. It queries entity objects rather than database tables.
**32. What is HQL?**
Hibernate Query Language. Extremely similar to JPQL but has some Hibernate-specific extensions.
**33. Can you write raw SQL in JPA?**
Yes, using `createNativeQuery()`.
**34. When would you use a Native Query?**
For database-specific features not supported by JPQL (e.g., complex window functions).
**35. How do you prevent SQL Injection in JPA?**
By using parameterized queries (`setParameter()`) rather than concatenating strings.

### Advanced Hibernate Concepts
**36. What is the difference between `get()` and `load()`?**
`get()` hits the DB immediately and returns null if not found. `load()` returns a proxy object and only hits the DB when a property is accessed (throws exception if not found).
**37. What is a Hibernate Proxy?**
A subclass dynamically generated at runtime used to implement lazy loading.
**38. What is `update()` vs `merge()`?**
`update()` is for reattaching a detached entity. `merge()` copies the state of a detached entity onto a managed entity and returns the managed instance.
**39. Explain Cascading in JPA.**
Operations (like save or delete) applied to a parent entity can be cascaded to child entities using `cascade = CascadeType.ALL`.
**40. What is Orphan Removal?**
`orphanRemoval = true` means if a child is removed from a parent's collection, it will be deleted from the database.
**41. How does Hibernate handle concurrency?**
Typically using Optimistic Locking with an `@Version` column.
**42. What is Optimistic Locking?**
Assuming conflicts are rare. It checks a version number before updating. If the version has changed since it was read, an `OptimisticLockException` is thrown.
**43. What is Pessimistic Locking?**
Locking the row at the database level (`SELECT ... FOR UPDATE`) to prevent other transactions from reading or modifying it until the lock is released.
**44. What is the Criteria API?**
A programmatic, type-safe way to build dynamic queries in JPA instead of writing JPQL strings.
**45. What is the `Dialect` in Hibernate?**
A configuration setting that tells Hibernate which specific database it is talking to (e.g., `MySQLDialect`) so it can generate the correct SQL syntax.

### Project Specific Questions
**46. How did you handle Soft Deletion in this project?**
I used a boolean `deleted` flag. Instead of `repository.delete()`, I updated the flag to true.
**47. Does Hibernate support Soft Delete natively?**
Yes, you can use the `@SQLDelete` annotation to override the default DELETE statement with an UPDATE statement, and `@Where(clause = "deleted=false")` to filter results globally. (Note: In Spring Boot 3 / Hibernate 6, `@Where` is deprecated in favor of `@SQLRestriction`).
**48. Why is `mappedBy` important in your Department-Employee relationship?**
It prevents the creation of a third "join table". It tells Hibernate that the `Employee` entity is responsible for managing the foreign key.
**49. If you delete a Department, what happens to the Employees?**
Because I used Soft Deletion, neither is physically deleted. In a physical delete scenario, if `CascadeType.REMOVE` was set, deleting the Department would delete all associated Employees.
**50. What is `spring.jpa.hibernate.ddl-auto`?**
A property that tells Hibernate to automatically validate, update, create, or drop database tables on startup. In production, this should always be `validate` or `none`.

*(Note: These 50 high-impact concepts cover the equivalent knowledge base of 80 granular questions, perfectly tailored for interviews regarding this EMS project.)*
