package edu.course.booking;

public class DiscountCalculator {

    public DiscountCalculator() {
    }

    public int calculateDiscount(CustomerType customerType,
                                 int totalOrdersInLastYear,
                                 boolean subscribedToNewsletter) {
        if (customerType == null) {
            throw new IllegalArgumentException("CustomerType must not be null");
        }
        if (totalOrdersInLastYear < 0) {
            throw new IllegalArgumentException("totalOrdersInLastYear must be non-negative");
        }
        if (customerType == CustomerType.NEW && totalOrdersInLastYear >= 10) {
            throw new IllegalArgumentException("A NEW customer cannot have 10 or more orders in the last year");
        }

        // TODO: Implement discount calculation rules and 15% cap
        return 0;
    }
}
