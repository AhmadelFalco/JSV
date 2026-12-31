package edu.course.booking;

public class BookingManager {
    private final IPaymentGateway paymentGateway;
    private final INotificationService notificationService;
    private final IEventRepository eventRepository;
    private final DiscountCalculator discountCalculator;

    public BookingManager(IPaymentGateway paymentGateway, INotificationService notificationService,
                          IEventRepository eventRepository) {
        this(paymentGateway, notificationService, eventRepository, new DiscountCalculator());
    }

    public BookingManager(IPaymentGateway paymentGateway, INotificationService notificationService,
                          IEventRepository eventRepository, DiscountCalculator discountCalculator) {
        this.paymentGateway = paymentGateway;
        this.notificationService = notificationService;
        this.eventRepository = eventRepository;
        this.discountCalculator = discountCalculator;
    }

    public BookingResult processBooking(BookingRequest request) {
        // (M1-US2) Ahmad Emad's validation
        validateRequest(request);

        if (eventRepository.isSoldOut(request.getEventId())) {
            throw new IllegalStateException("Event is sold out");
        }

        int subtotalInCents = request.getTicketQuantity() * request.getPricePerTicketInCents();
        int discountPercentage = discountCalculator.calculateDiscount(
                request.getCustomerType(),
                request.getTotalOrdersInLastYear(),
                request.isSubscribedToNewsletter());
        int discountInCents = (subtotalInCents * discountPercentage) / 100;
        int finalAmountInCents = subtotalInCents - discountInCents;

        String transactionId;
       
        try {
            transactionId = paymentGateway.processPayment(finalAmountInCents);
        } catch (RuntimeException e) {
            throw new PaymentFailedException("Payment processing failed: " + e.getMessage());
        }
     

        eventRepository.saveBooking(request);
        notificationService.sendConfirmation(request);

        return new BookingResult(true, transactionId);
    }

    private void validateRequest(BookingRequest request) {
        if (request == null ||
            request.getCustomerId() == null || request.getCustomerId().isBlank() ||
            request.getEventId() == null || request.getEventId().isBlank() ||
            request.getTicketQuantity() < 1 || request.getTicketQuantity() > 5 ||
            request.getPricePerTicketInCents() <= 0) {
            throw new IllegalArgumentException("Invalid booking request");
        }
    }
}
