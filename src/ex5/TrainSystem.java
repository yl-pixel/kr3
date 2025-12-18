package ex5;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TrainSystem {
    private static final List<Train> trains = new ArrayList<>();
    private static final List<Passenger> passengers = new ArrayList<>();

    public static void init() {
        // Для прикладу
        trains.add(new Train(Station.KYIV, LocalDateTime.parse("2025-01-01T12:00:00"), 100.01));
        trains.add(new Train(Station.LVIV, LocalDateTime.parse("2025-01-02T12:00:00"), 200.02));
        trains.add(new Train(Station.KHARKIV, LocalDateTime.parse("2025-01-03T12:00:00"), 300.03));
        trains.add(new Train(Station.ODESA, LocalDateTime.parse("2025-01-04T12:00:00"), 400.04));
    }

    public static Ticket getTicket(Passenger passenger, Station destination, LocalDate date) {
        passengers.add(passenger);
        Train train = findTrainByDestinationAndDate(destination, date);
        return new Ticket(
                train,
                passenger,
                train.dateTimeOfDeparture(),
                train.ticketPrice()
        );
    }

    private static Train findTrainByDestinationAndDate(Station destination, LocalDate date) {
        return trains.stream()
                .filter(train -> train.destination().equals(destination))
                .filter(train -> train.dateTimeOfDeparture().toLocalDate().equals(date))
                .findFirst()
                .orElseThrow();
    }

    public static void listPassengers() {
        System.out.println("System: Зареєстровані пасажири:");
        for (Passenger passenger : passengers) {
            System.out.println("    ID: " + passenger.id() + ", Ім'я: " + passenger.firstName() + " " + passenger.lastName());
        }
    }
}
