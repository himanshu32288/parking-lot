package service;

import entity.Ticket;

public interface PriceCalculationStrategy {
    double calculatePrice(Ticket ticket);
}
