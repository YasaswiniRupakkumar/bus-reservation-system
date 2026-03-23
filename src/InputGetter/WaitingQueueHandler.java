package InputGetter;

import HashMap.MyHashMap;
import Model.Bus;
import Model.Customer;
import Model.Reservation;
import Repository.Repository;
import DoublyLinkedList.DoublyNode;
import DoublyLinkedList.DoublyLinkedList;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Function;
import java.util.function.Predicate;

import static Search.Search.*;

public class WaitingQueueHandler {
    List<Object> inputs = new ArrayList<>();

    Scanner sc = new Scanner(System.in);
    Repository repo = Repository.getInstance();

    DoublyLinkedList reservationList = repo.getReservationList();
    MyHashMap<String, DoublyNode> reservationRefMap = repo.getReservationRefSearchMap();

    int reservationCounter = 0;

    List<String> prompts = List.of(
            "Enter Bus ID >> ",
            "Enter Seat Number >> ",
             "Enter Customer ID >> "
    );

    // Validation functions, now using Validate class methods
    List<Predicate<String>> validators = List.of(
            Validate::busIdExists,    // Validate bus ID format and existence
            s -> {
                try {
                    int seatNum = Integer.parseInt(s.trim());
                    Bus bus = searchBusByIdHelper((String) inputs.get(0), false);
                    return bus != null && seatNum >= 1 && seatNum <= bus.getTotalSeats();
                } catch (NumberFormatException e) {
                    return false;
                }
            },
            Validate::customerIdExists  // Validate customer ID format and existence
    );

    List<String> errorMessages = List.of(
            "Bus not found or invalid Bus ID!",
            "Invalid seat number or seat out of range!",
            "Customer not found or invalid Customer ID!"
    );

    List<Function<String, Object>> parsers = List.of(
            String::trim,
            s -> Integer.parseInt(s.trim()),
            String::trim
    );

    public void processWaitingQueueForSeat() {

        for (int i = 0; i < prompts.size(); i++) {
            String input = Validate.promptUntilValid(
                    sc,
                    prompts.get(i),
                    validators.get(i),
                    errorMessages.get(i)
            );

            inputs.add(parsers.get(i).apply(input));
        }

        String busId = (String) inputs.get(0);
        int seatNum = (int) inputs.get(1);
         String customerId = (String) inputs.get(2);  // removed

        Bus bus = searchBusByIdHelper(busId, false);
        Customer customer = searchCustomerByIdHelper(customerId, false);  // removed

        if (!bus.isSeatAvailableNow(seatNum)) {
            System.out.println("Seat " + seatNum + " is not available now.");
            return;
        }

        if (!bus.isCustomerFirstInQueue(seatNum, customerId)) {
            System.out.println("Seat " + seatNum + " is not available for customer " + customerId + ".");
            return;
        }

        // Dequeue this customer from the waiting queue
        bus.getRegisteredSeatNums().get(seatNum).dequeue();

        // Remove seat from available now list since allocated
        bus.seatsAvailableNow.remove(Integer.valueOf(seatNum));

        // Create a new reservation for this seat
        Reservation reservation = new Reservation();
        reservation.setBusId(busId);
        reservation.setCustomerId(customerId);
        List<Integer> seats = new ArrayList<>();
        seats.add(seatNum);
        reservation.setSeatNumbers(seats);
        reservation.setReservationId("R" + reservationCounter++);

        // Save reservation in doubly linked list and reference map
        DoublyNode nodeRef = reservationList.insert(reservation);
        reservationRefMap.put(reservation.getReservationId(), nodeRef);

        // Add reservation to customer's doubly linked list
        customer.addReservation(reservation);

        System.out.println("Reservation Confirmed!");
        System.out.println(reservation);
    }
}