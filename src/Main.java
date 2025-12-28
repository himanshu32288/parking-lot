import entity.*;
import service.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
        ParkingLot parkingLot = ParkingLot.getInstance("Park+", 3, 5, 10, 5);
        HourBasedPriceCalculation priceCalculationService = new HourBasedPriceCalculation();
        PaymentService paymentService = new PaymentService(priceCalculationService);

        EntryGate entryGate = new EntryGate("1", parkingLot);
        ExitGate exitGate = new ExitGate("2", parkingLot, paymentService);
        Vehicle heroPlus = new MotorCycle("DL-7T-AT-3524");
        Vehicle triumph = new MotorCycle("DL-4K-AT-5356");
        Car car = new Car("TN-9T-KH-9384");


        Truck truck = new Truck("PJ-6G-LO-3145");
        Ticket heroPlusTicket = entryGate.processEntry(heroPlus);

        Thread.sleep(1000);
        Ticket triumpTicket = entryGate.processEntry(triumph);
        Thread.sleep(1000);

        Ticket carTicket = entryGate.processEntry(car);
        Thread.sleep(1000);

        Ticket truckTicket = entryGate.processEntry(truck);
        Thread.sleep(1000);
        truckTicket.setExitTime(System.currentTimeMillis());
        carTicket.setExitTime(System.currentTimeMillis());
        triumpTicket.setExitTime(System.currentTimeMillis());
        heroPlusTicket.setExitTime(System.currentTimeMillis());

        double price = exitGate.processExit(truckTicket, priceCalculationService.calculatePrice(truckTicket));
        System.out.println("Truck Exit Price: " + price);
        double price1 = exitGate.processExit(carTicket, priceCalculationService.calculatePrice(carTicket));
        System.out.println("Car Exit Price: " + price1);
        double price2 = exitGate.processExit(heroPlusTicket, priceCalculationService.calculatePrice(heroPlusTicket));
        System.out.println("Triumph Exit Price: " + price2);
        double price3 = exitGate.processExit(triumpTicket, priceCalculationService.calculatePrice(triumpTicket));
        System.out.println("Hero Plus Exit Price: " + price3);
    }
}