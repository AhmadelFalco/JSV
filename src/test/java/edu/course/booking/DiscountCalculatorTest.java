package edu.course.booking;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DiscountCalculatorTest {

    @ParameterizedTest
    @CsvSource({
            "NEW, 0, false, 5",
            "NEW, 0, true, 7",

            "REGULAR, 0, false, 8",
            "REGULAR, 0, true, 10",
            "REGULAR, 10, false, 13",
            "REGULAR, 10, true, 15",

            "PREMIUM, 0, false, 10",
            "PREMIUM, 0, true, 12",
            "PREMIUM, 10, false, 15",
            "PREMIUM, 10, true, 15"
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
}