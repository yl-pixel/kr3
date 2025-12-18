package ex5;

import java.time.LocalDateTime;

public class Ticket {
    private static int idCount = 0;

    private final int id;
    private final Train train;
    private final Passenger passenger;
    private final LocalDateTime travelDateTime;
    private final double price;
    private boolean isPaid;

    public Ticket(Train train, Passenger passenger, LocalDateTime travelDateTime, double price) {
        id = idCount++;
        this.train = train;
        this.passenger = passenger;
        this.travelDateTime = travelDateTime;
        this.price = price;
        this.isPaid = false;
    }

    public int id() {
        return id;
    }

    public Train train() {
        return train;
    }

    public Passenger passenger() {
        return passenger;
    }

    public LocalDateTime travelDateTime() {
        return travelDateTime;
    }

    public double price() {
        return price;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public void setPaid(boolean paid) {
        isPaid = paid;
    }
}
