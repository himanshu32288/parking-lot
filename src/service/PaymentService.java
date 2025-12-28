package service;

import entity.Ticket;

public class PaymentService {
    private PriceCalculationStrategy pricingStrategy;

    public PaymentService(PriceCalculationStrategy strategy) {
        this.pricingStrategy = strategy;
    }

    public void setPricingStrategy(PriceCalculationStrategy strategy) {
        this.pricingStrategy = strategy;
    }

    public double calculateFee(Ticket ticket) {
        return pricingStrategy.calculatePrice(ticket);
    }

    public boolean processPayment(Ticket ticket, double amount) {
        double fee = calculateFee(ticket);
        if (amount >= fee) {
            ticket.markExit();
            return true;
        }
        return false;
    }
}
