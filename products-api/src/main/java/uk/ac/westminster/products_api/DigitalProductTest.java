package uk.ac.westminster.products_api;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DigitalProductTest {

    private DigitalProduct ebook;

    @BeforeEach
    void setUp() {
        ebook = new DigitalProduct(1L, "E-book", 9.99, "https://example.com/e", 2.0);
    }

    @Test
    void shouldUpdatePriceWhenValid() {
        ebook.setPrice(5.00);
        assertEquals(5.00, ebook.getPrice(), 0.001);
    }

    @Test
    void shouldThrowWhenPriceIsNegative() {
        assertThrows(IllegalArgumentException.class, () -> ebook.setPrice(-1.0));
    }

    @Test
    void shouldApplyDiscountWhenRateIsOrdinary() {
        ebook.applyDiscount(0.10);
        assertEquals(8.991, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldAcceptDiscountWhenRateIsZero() {
        ebook.applyDiscount(0);
        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldAcceptDiscountWhenRateIsExactlyTwentyPercent() {
        ebook.applyDiscount(0.20);
        assertEquals(7.992, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldRejectDiscountWhenRateJustAboveLimit() {
        assertThrows(IllegalArgumentException.class, () -> ebook.applyDiscount(0.21));
    }

    @Test
    void shouldRejectDiscountWhenRateIsNegative() {
        assertThrows(IllegalArgumentException.class, () -> ebook.applyDiscount(-0.01));
    }

    @Test
    void shouldKeepPriceWhenDiscountIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> ebook.applyDiscount(0.21));
        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }
}