package edu.course.booking;

public class BookingRequest {
    private String customerId;
    private String eventId;
    private int ticketQuantity;
    private int pricePerTicketInCents;
    private CustomerType customerType;
    private int totalOrdersInLastYear;
    private boolean subscribedToNewsletter;

    public BookingRequest(String customerId, String eventId, int ticketQuantity, int pricePerTicketInCents) {
        this(customerId, eventId, ticketQuantity, pricePerTicketInCents, CustomerType.NEW, 0, false);
    }

    public BookingRequest(String customerId, String eventId, int ticketQuantity, int pricePerTicketInCents,
                          CustomerType customerType, int totalOrdersInLastYear, boolean subscribedToNewsletter) {
        this.customerId = customerId;
        this.eventId = eventId;
        this.ticketQuantity = ticketQuantity;
        this.pricePerTicketInCents = pricePerTicketInCents;
        this.customerType = customerType;
        this.totalOrdersInLastYear = totalOrdersInLastYear;
        this.subscribedToNewsletter = subscribedToNewsletter;
    }

    public String getCustomerId() { return customerId; }
    public String getEventId() { return eventId; }
    public int getTicketQuantity() { return ticketQuantity; }
    public int getPricePerTicketInCents() { return pricePerTicketInCents; }
    public CustomerType getCustomerType() { return customerType; }
    public int getTotalOrdersInLastYear() { return totalOrdersInLastYear; }
    public boolean isSubscribedToNewsletter() { return subscribedToNewsletter; }
}