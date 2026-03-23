package InputGetter;

import HashMap.MyHashMap;
import Model.Bus;
import Model.Reservation;
import Repository.Repository;
import DoublyLinkedList.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Function;
import java.util.function.Predicate;

import static Search.Search.searchBusByIdHelper;

public class SeatChangeRequest {
    Scanner sc = new Scanner(System.in);

    // Prompts
    List<String> prompts = List.of(
            "Enter Customer ID >> ",
            "Enter Current Reservation ID >> ",
            "Enter Desired Seat Numbers (comma-separated) >> "
    );

    // Validators
    List<Predicate<String>> validators = List.of(
            Validate::customerIdExists,
            Validate::reservationIdExists,
            s -> s.matches("^\\d+(,\\d+)*$")  // One or more numbers separated by commas
    );

    // Error messages
    List<String> errorMessages = List.of(
            "Invalid Customer ID!",
            "Invalid Reservation ID!",
            "Invalid Seat Number format!"
    );

    // Parsers
    List<Function<String, ?>> parsers = List.of(
            String::trim,
            String::trim,
            SeatChangeRequest::parseSeatNumbers
    );

    // Parser for seat number string
    private static List<Integer> parseSeatNumbers(String input) {
        String[] parts = input.split(",");
        List<Integer> seats = new ArrayList<>();
        for (String part : parts) {
            seats.add(Integer.parseInt(part.trim()));
        }
        return seats;
    }

    public void getSeatChangeRequest() {
        Object[] results = new Object[3];

        for (int i = 0; i < 3; i++) {
            String input = Validate.promptUntilValid(sc, prompts.get(i), validators.get(i), errorMessages.get(i));
            results[i] = parsers.get(i).apply(input);
        }

        String customerId = (String) results[0];
        String reservationId = (String) results[1];
        List<Integer> newSeatNumbers = (List<Integer>) results[2];

        MyHashMap<String, DoublyNode> reservationMap = Repository.getInstance().getReservationRefSearchMap();
        DoublyNode node = reservationMap.get(reservationId);

        if (node == null) {
            System.out.println("Reservation not found.");
            return;
        }

        Reservation reservation = (Reservation) node.data;

        if (!reservation.getCustomerId().equals(customerId)) {
            System.out.println("Reservation does not belong to the provided Customer ID.");
            return;
        }

        Bus bus = searchBusByIdHelper(reservation.getBusId(), false);
        if (bus == null) {
            System.out.println("Associated bus not found.");
            return;
        }

        List<Integer> validSeats = new ArrayList<>();
        List<Integer> unavailableSeats = new ArrayList<>();

        for (int seat : newSeatNumbers) {
            if (seat < 1 || seat > bus.getTotalSeats()) {
                System.out.println("Seat number " + seat + " is out of range.");
                continue;
            }

            if (!bus.isCurrentlyRegistered(seat) || bus.queueIsEmpty(seat)) {
                validSeats.add(seat);
            } else {
                unavailableSeats.add(seat);
            }
        }

        if (!validSeats.isEmpty()) {
            // Remove old reserved seats
            bus.removeSeatRegistration(reservation.getSeatNumbers());

            // Register new valid seats
            bus.addRegisteredSeatNums(validSeats);
            reservation.setSeatNumbers(validSeats);
            System.out.println("Seats successfully changed to: " + validSeats);
        }

        if (!unavailableSeats.isEmpty()) {
            System.out.println("The following seats are currently taken: " + unavailableSeats);
            System.out.print("Would you like to join the waiting queue for these seats? (yes/no): ");
            String choice = sc.nextLine().trim().toLowerCase();

            if (choice.equals("yes")) {
                for (int seat : unavailableSeats) {
                    bus.addToWaitingQueue(seat, customerId);
                }
                System.out.println("You have been added to the queue for: " + unavailableSeats);
            } else {
                System.out.println("Skipped queuing for unavailable seats.");
            }
        }

        if (validSeats.isEmpty() && unavailableSeats.isEmpty()) {
            System.out.println("No valid seat change was made.");
        }
    }
}