package InputGetter;

import HashMap.MyHashMap;
import Model.Bus;
import Model.Customer;
import Model.Reservation;
import Repository.Repository;
import DoublyLinkedList.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

import static Search.Search.*;

public class GetReservationDetails {
    static int cnt = 1;
    static Scanner sc = new Scanner(System.in);
    static DoublyLinkedList ReservationList = Repository.getInstance().getReservationList();
    static MyHashMap<String, DoublyNode> ReservationRefSearchMap = Repository.getInstance().getReservationRefSearchMap();

    // Validators for Customer ID, Bus ID, and Seat Numbers
    static List<Predicate<String>> validatorFunctions = List.of(
            Validate::customerIdExists,          // Validate these with the pre-existing instances
            Validate::busIdExists,
            s -> s.matches("^\\d+(,\\d+)*$")
    );

    static List<String> errorMessages = List.of(
            "Invalid Customer ID!",
            "Invalid Bus ID!",
            "Invalid Seat Numbers!"
    );

    // Parsers to convert input string to required types
    static List<Function<String, ?>> parsers = List.of(
            s -> s,                // Customer ID as String
            s -> s,                // Bus ID as String
            GetReservationDetails::parseSeatNumbers // Convert seat numbers string to List<Integer>
    );

    static List<String> prompts = List.of(
            "Enter Customer ID >> ",
            "Enter Bus ID >> ",
            "Enter Desired Seat Number/s (comma separated) >> "
    );

    // Helper method to parse comma-separated seat numbers to List<Integer>
    private static List<Integer> parseSeatNumbers(String s) {
        String[] parts = s.split(",");
        List<Integer> seatNums = new ArrayList<>();
        for (String part : parts) {
            seatNums.add(Integer.parseInt(part.trim()));
        }
        return seatNums;
    }

    public static void enterSingleEntry() {
        Reservation r = new Reservation();

        List<Consumer<Object>> setters = List.of(
                obj -> r.setCustomerId((String) obj),
                obj -> r.setBusId((String) obj),
                obj -> r.setSeatNumbers((List<Integer>) obj)
        );

        r.setReservationId("R" + cnt);

        // Loop only 3 times because you have 3 inputs
        for (int i = 0; i < 3; i++) {
            String input = Validate.promptUntilValid(
                    sc,
                    prompts.get(i),
                    validatorFunctions.get(i),
                    errorMessages.get(i)
            );
            Object parsedValue = parsers.get(i).apply(input);
            setters.get(i).accept(parsedValue);
        }

        List<Integer> invalidSeats = new ArrayList<>();
        List<Integer> validSeats = new ArrayList<>();
        List<Integer> validSeatsFromQueue = new ArrayList<>();

        Bus b = searchBusByIdHelper(r.getBusId(), false);
        if (b == null) {
            System.out.println("Bus not found!");
            return;
        }

        // Step 1: Validate seat numbers and categorize
        for (int seat : r.getSeatNumbers()) {
            if (seat < 1 || seat > b.getTotalSeats()) {
                System.out.println("Invalid seat number: " + seat);
                continue;
            }

            if (b.isCurrentlyRegistered(seat)) { // checks if hashmap, waiting queue exists/ is initialized
                if (b.queueIsEmpty(seat)) { // seat is registered
                    invalidSeats.add(seat); // Seat already taken
                } else {
                    if(b.isCustomerFirstInQueue(seat, r.getCustomerId())) { // error here!!!
                        validSeatsFromQueue.add(seat); // This customer is the first person in the waiting queue
                    }
                    else {
                        invalidSeats.add(seat); // Seat already taken with wait queue
                    }
                }
            } else {
                validSeats.add(seat); // seat is not registered yet
            }
        }

        // Step 2: Register valid seats
        if (!validSeats.isEmpty()) {
            b.addRegisteredSeatNums(validSeats);  // register seats
            r.setSeatNumbers(validSeats);         // Update reservation with valid seats only
            DoublyNode ref = ReservationList.insert(r);
            ReservationRefSearchMap.put(r.getReservationId(), ref);
            searchCustomerByIdHelper(r.getCustomerId(), false).addReservation(r);
            System.out.println("Reservation created for seats: " + validSeats);
        }

        if (!validSeatsFromQueue.isEmpty()) {
            for(int seat : validSeatsFromQueue) {
                b.addRegistrationFromQueue(seat);
            }
            System.out.println("Reservation created for seats from queue: " + validSeatsFromQueue);
        }

        // Step 3: Handle unavailable seats
        if (!invalidSeats.isEmpty()) {
            System.out.println("The following seats are unavailable: " + invalidSeats);
            System.out.print("Do you want to wait in queue for these seats? (yes/no): ");

            Scanner sc = new Scanner(System.in);
            String choice = sc.nextLine().trim().toLowerCase();

            if (choice.equals("yes")) {
                for (int seat : invalidSeats) {
                    b.addToWaitingQueue(seat, r.getCustomerId());
                }
            } else {
                System.out.println("Skipped queuing for unavailable seats.");
            }
        }

        if(!validSeats.isEmpty() || !validSeatsFromQueue.isEmpty()) {
            System.out.println("Reservation successfully created: "+r.getReservationId());
        }

        cnt++;
    }
}
