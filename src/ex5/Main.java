package ex5;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        TrainSystem.init();
        Passenger passenger1 = new Passenger("Ivan", "Petrenko");

        passenger1.placeOrder(Station.KYIV, LocalDate.parse("2025-01-01"));
        passenger1.payTicket(0);

        Passenger passenger2 = new Passenger("Oleg", "Stefanuk");

        passenger2.placeOrder(Station.ODESA, LocalDate.parse("2025-01-04"));
        passenger2.payTicket(1);

        TrainSystem.listPassengers();
    }
}
