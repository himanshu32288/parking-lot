package service;

import entity.Ticket;

public class ExitGate {
    private final String gateId;
    private final ParkingLot parkingLot;
    private final PaymentService paymentService;

    public ExitGate(String gateId, ParkingLot parkingLot, PaymentService paymentService) {
        this.gateId = gateId;
        this.parkingLot = parkingLot;
        this.paymentService = paymentService;
    }

    public double processExit(Ticket ticket, double payment) {
        double fee = paymentService.calculateFee(ticket);

        if (paymentService.processPayment(ticket, payment)) {
            parkingLot.unparkVehicle(ticket);
            return fee;
        }
        return -1;
    }

    public String getGateId() { return gateId; }
}
