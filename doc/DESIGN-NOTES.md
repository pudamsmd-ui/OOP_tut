# Design Notes

**Modularity:** `ProductService` holds only business rules (filtering, summaries, 404 checks) and talks to storage solely through the `ProductRepository` interface, so storage lives entirely in `InMemoryProductRepository` and neither class needs to know how the other works.

**Testability:** Because `ProductService` receives its `ProductRepository` through the constructor instead of creating it, a unit test can pass in a fake or mock repository and check behaviour such as `getProductById` throwing `ProductNotFoundException` without starting Spring.

**Cost of change:** Swapping the `LinkedHashMap` in `InMemoryProductRepository` for a real database means writing one new class that implements `ProductRepository`, with no edits to `ProductService` or `ProductController`.