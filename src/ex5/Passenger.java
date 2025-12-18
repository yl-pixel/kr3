package ex5;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Passenger {
    private static int idCount = 0;

    private final int id;
    private String firstName;
    private String lastName;
    private final List<Ticket> tickets = new ArrayList<>();

    public Passenger(String firstName, String lastName) {
        id = idCount++;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public void placeOrder(Station destination, LocalDate date) {
        Ticket ticket = TrainSystem.getTicket(this, destination, date);
        tickets.add(ticket);
        System.out.println(firstName + " " + lastName + ": Отримано білет з ID [" + ticket.id() + "] та вартістю " + ticket.price() + " грн.");
    }

    public void payTicket(int id) {
        Ticket ticket = tickets.stream()
                .filter(t -> t.id() == id)
                .findFirst()
                .orElseThrow();
        ticket.setPaid(true);
        System.out.println(firstName + " " + lastName + ": Сплачено " + ticket.price() + " грн.");
    }

    public int id() {
        return id;
    }

    public String firstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String lastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public List<Ticket> tickets() {
        return tickets;
    }
}
