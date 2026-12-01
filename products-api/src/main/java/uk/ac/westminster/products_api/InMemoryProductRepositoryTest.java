package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InMemoryProductRepositoryTest {

    private final InMemoryProductRepository repository = new InMemoryProductRepository();

    @Test
    void shouldAssignIdWhenSavingNewProduct() {
        Product saved = repository.save(
                new DigitalProduct(null, "Guide", 5.0, "https://example.com/g", 1.0));
        assertNotNull(saved.getId());
    }

    @Test
    void shouldReturnEmptyWhenIdDoesNotExist() {
        assertTrue(repository.findById(999L).isEmpty());
    }

    @Test
    void shouldRemoveProductWhenDeleted() {
        Product saved = repository.save(
                new DigitalProduct(null, "Guide", 5.0, "https://example.com/g", 1.0));
        repository.delete(saved.getId());
        assertTrue(repository.findById(saved.getId()).isEmpty());
    }
}