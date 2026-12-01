# Design Notes — Tutorial 7

**Modularity:** I applied the Dependency Inversion Principle so that `ProductService` depends only on the `ProductRepository` interface (`repository/ProductRepository.java`), while all storage lives in `repository/InMemoryProductRepository.java`.

**Testability:** Because `ProductController` and `ProductService` now receive their dependencies through constructors instead of `@Autowired` fields, a test can create them with `new` and pass in a fake or mock `ProductRepository`, which was not possible with the field injection used in Lecture 6.

**Swap test:** Moving to a database would only need a new class such as `JdbcProductRepository` implementing `ProductRepository`, while `ProductService`, `ProductController` and `GlobalExceptionHandler` would not change a single line.
