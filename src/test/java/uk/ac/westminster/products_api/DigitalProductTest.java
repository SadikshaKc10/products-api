package uk.ac.westminster.products_api;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DigitalProductTest {

    private Digitalproduct ebook;

    @BeforeEach
    void setUp() {
        ebook = new Digitalproduct(1L, "E-book", 9.99, "/dl/1", 4.2);
    }

    @Test
    void shouldUpdatePriceWhenValid() {
        ebook.setPrice(7.49);

        assertEquals(7.49, ebook.getPrice(), 0.001);
    }

    @Test
    void shouldRejectNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> ebook.setPrice(-0.01));
    }

    @Test
    void shouldAcceptZeroPrice() {
        ebook.setPrice(0);

        assertEquals(0.0, ebook.getPrice(), 0.001);
    }

    @Test
    void shouldApplyOrdinaryDiscount() {
        ebook.applyDiscount(0.10);

        assertEquals(8.991, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldKeepFullPriceWhenDiscountIsZero() {
        ebook.applyDiscount(0);

        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldAcceptMaximumDiscountOfTwentyPercent() {
        ebook.applyDiscount(0.20);

        assertEquals(7.992, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldRejectDiscountJustAboveMaximum() {
        assertThrows(IllegalArgumentException.class, () -> ebook.applyDiscount(0.21));
    }

    @Test
    void shouldRejectNegativeDiscount() {
        assertThrows(IllegalArgumentException.class, () -> ebook.applyDiscount(-0.01));
    }

    @Test
    void shouldKeepPriceUnchangedWhenDiscountRejected() {
        assertThrows(IllegalArgumentException.class, () -> ebook.applyDiscount(0.21));

        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }
}
