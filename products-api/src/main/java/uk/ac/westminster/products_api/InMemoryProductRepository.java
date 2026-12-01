package uk.ac.westminster.products_api;

import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class InMemoryProductRepository implements ProductRepository {

    private final Map<Long, Product> store = new LinkedHashMap<>();
    private Long nextId = 1L;

    public InMemoryProductRepository() {
        save(new PhysicalProduct(null, "Laptop", 250000.0, 1.8, "35x24x2 cm"));
        save(new DigitalProduct(null, "Ebook", 1500.0, "https://example.com/ebook", 12.5));
    }

    @Override
    public Product save(Product product) {
        if (product.getId() == null) {
            product.setId(nextId++);
        }
        store.put(product.getId(), product);
        return product;
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public void delete(Long id) {
        store.remove(id);
    }
}