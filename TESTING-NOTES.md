# Testing Notes — Tutorial 8

**What I tested and why:** `DigitalProductTest` checks the price rule in `Product.setPrice` and the 0–20% discount rule in `Digitalproduct.applyDiscount` at both boundaries (0 and 0.20) and just outside them (-0.01 and 0.21), and writing `shouldRejectNegativePrice` exposed a real bug: `setPrice` accepted negative prices until I added the check.

**Why the repository is mocked:** `ProductServiceTest` gives `ProductService` a Mockito `@Mock` of the `ProductRepository` interface, so a failing test there points at a business rule in the service (such as `deleteProduct` never reaching `repository.delete` for a missing id, checked with `verify(repository, never())`) rather than at storage, which `InMemoryProductRepositoryTest` tests separately with a real instance.

**What coverage showed and what is not tested:** every public method of `ProductService` and `InMemoryProductRepository` is now run by at least one test, `ProductControllerTest` checks the 404 from `GlobalExceptionHandler` with `@WebMvcTest`, and the parts still untested are `CustomerController`, `HelloController` and the POST and DELETE endpoints of `ProductController`.
