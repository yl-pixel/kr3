package ex5;

import java.time.LocalDateTime;

public class Train {
    private static int idCount = 0;

    private final int id;
    private final Station destination;
    private final LocalDateTime dateTimeOfDeparture;
    private final double ticketPrice;

    public Train(Station destination, LocalDateTime dateTimeOfDeparture, double ticketPrice) {
        id = idCount++;
        this.destination = destination;
        this.dateTimeOfDeparture = dateTimeOfDeparture;
        this.ticketPrice = ticketPrice;
    }

    public Station destination() {
        return destination;
    }

    public LocalDateTime dateTimeOfDeparture() {
        return dateTimeOfDeparture;
    }

    public double ticketPrice() {
        return ticketPrice;
    }
}
