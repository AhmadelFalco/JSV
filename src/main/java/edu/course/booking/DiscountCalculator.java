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

        int discount = 5; // Base discount

        if (subscribedToNewsletter) {
            discount += 2;
        }

        switch (customerType) {
            case NEW:
                discount += 0;
                break;
            case REGULAR:
                discount += 3;
                break;
            case PREMIUM:
                discount += 5;
                break;
        }

        if (totalOrdersInLastYear >= 10) {
            discount += 5;
        }

        return Math.min(discount, 15);
    }
}
