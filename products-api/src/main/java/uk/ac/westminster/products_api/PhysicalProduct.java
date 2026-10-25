package uk.ac.westminster.products_api;

/**
 * A Physical Product IS-A Product because every shipped item shares core attributes like id, name, and price.
 * Non-example (HAS-A relationship): ShoppingCart, Order, or Warehouse contain products rather than inheriting from Product.
 */
public class PhysicalProduct extends Product {
    private double weightKg;
    private String dimensions;

    // No-arg constructor required by Jackson
    public PhysicalProduct() {
    }

    // Full constructor passing shared fields to the parent via super(...)
    public PhysicalProduct(Long id,
                           String name,
                           double price,
                           double weightKg,
                           String dimensions) {
        super(id, name, price); // MUST be the first statement
        this.weightKg = weightKg;
        this.dimensions = dimensions;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public String getDimensions() {
        return dimensions;
    }
}