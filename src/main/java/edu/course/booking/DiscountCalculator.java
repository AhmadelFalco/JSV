package edu.course.booking;

public class DiscountCalculator {

    /**
     * Calculates the discount percentage (0 to 15, inclusive).
     *
     * Rules:
     * - Base discount: 5% for every valid customer
     * - Newsletter subscriber: +2%
     * - Customer type bonus: NEW 0%, REGULAR 3%, PREMIUM 5%
     * - Loyalty bonus: +5% when totalOrdersInLastYear >= 10
     * - Maximum final discount: 15%
     *
     * @throws IllegalArgumentException if customerType is null,
     *                                  totalOrdersInLastYear is negative,
     *                                  or customerType is NEW with 10 or more orders.
     */
    public int calculateDiscount(CustomerType customerType, int totalOrdersInLastYear, boolean subscribedToNewsletter) {
        // TODO (Milestone 2): implement discount calculation rules
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
