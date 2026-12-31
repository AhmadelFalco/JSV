package edu.course.booking;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DiscountCalculatorTest {

    @ParameterizedTest
    @CsvSource({
            // PW-1
            "NEW, 0, true, 7",

            // PW-2
            "NEW, 9, false, 5",

            // PW-3
            "REGULAR, 10, true, 15",

            // PW-4
            "REGULAR, 0, false, 8",

            // PW-5
            "PREMIUM, 10, false, 15",

            // PW-6
            "PREMIUM, 9, true, 12"
    })
    void shouldCalculateDiscountCorrectly(
            CustomerType customerType,
            int totalOrdersInLastYear,
            boolean subscribedToNewsletter,
            int expectedDiscount) {

        DiscountCalculator calculator = new DiscountCalculator();

        int actualDiscount = calculator.calculateDiscount(
                customerType,
                totalOrdersInLastYear,
                subscribedToNewsletter
        );

        assertEquals(expectedDiscount, actualDiscount);
    }

    @Test
    void shouldApplyMaximumDiscountCap() {
        DiscountCalculator calculator = new DiscountCalculator();

        int actualDiscount = calculator.calculateDiscount(
                CustomerType.PREMIUM,
                10,
                true
        );

        assertEquals(15, actualDiscount);
    }

    @Test
    void shouldThrowExceptionWhenCustomerTypeIsNull() {
        DiscountCalculator calculator = new DiscountCalculator();

        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateDiscount(null, 0, false)
        );
    }

    @Test
    void shouldThrowExceptionWhenOrderCountIsNegative() {
        DiscountCalculator calculator = new DiscountCalculator();

        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateDiscount(CustomerType.REGULAR, -1, true)
        );
    }

    @Test
    void shouldThrowExceptionForNewCustomerWithTenOrders() {
        DiscountCalculator calculator = new DiscountCalculator();

        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateDiscount(CustomerType.NEW, 10, false)
        );
    }
}