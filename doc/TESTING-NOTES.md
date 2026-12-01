# Testing Notes

**Unit tests on the domain:** `DigitalProductTest` tests the discount rule directly on a plain `DigitalProduct` object, with boundary cases at exactly 0% and 20% and a rejected 21% in `shouldKeepPriceWhenDiscountIsRejected`, so a failure there points straight at `applyDiscount` and not at Spring or storage.

**Mocked repository:** In `ProductServiceTest` the `ProductRepository` is a Mockito mock, so a test such as `shouldNotDeleteWhenProductMissing` checks only the business rule that `ProductService.deleteProduct` throws `ProductNotFoundException` and never calls `delete`, and a failure means the rule is wrong, not the storage.

**Web layer slice:** `ProductControllerTest` uses `@WebMvcTest` with a `@MockitoBean` `ProductService`, so `shouldReturn404WhenProductMissing` proves only that `ProductController` turns a `ProductNotFoundException` into an HTTP 404, while `InMemoryProductRepositoryTest` separately checks real storage behaviour such as `shouldRemoveProductWhenDeleted`.