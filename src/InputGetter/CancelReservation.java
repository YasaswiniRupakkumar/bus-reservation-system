package InputGetter;

import DoublyLinkedList.*;
import HashMap.MyHashMap;
import Model.Bus;
import Model.Customer;
import Model.Reservation;
import Repository.Repository;

import java.util.List;
import java.util.Scanner;
import java.util.function.Function;
import java.util.function.Predicate;

public class CancelReservation {
    static Scanner sc = new Scanner(System.in);

    // Use the actual reservation existence validator
    static Predicate<String> validator = Validate::reservationIdExists;

    static String prompt = "Enter Reservation ID >> ";
    static String errorMessage = "Invalid Reservation ID! Must be a valid existing reservation like R1, R10.";

    static Function<String, String> parser = String::trim;

    // Access the global maps and lists
    static MyHashMap<String, DoublyNode> ReservationRefSearchMap = Repository.getInstance().getReservationRefSearchMap();
    static DoublyLinkedList ReservationList = Repository.getInstance().getReservationList();

    public static String getReservationId() {
        String input = Validate.promptUntilValid(sc, prompt, validator, errorMessage);
        return parser.apply(input);
    }

    public static void processCancellation() {
        String reservationId = getReservationId();

        DoublyNode node = ReservationRefSearchMap.get(reservationId);
        if (node == null || !(node.data instanceof Reservation)) {
            System.out.println("No reservation found with ID: " + reservationId);
            return;
        }

        Reservation reservation = (Reservation) node.data;

        // Step 1: Remove reservation from Bus
        Bus bus = Repository.getInstance().getBusMap().get(reservation.getBusId());
        if (bus != null) {
            List<Integer> seats = reservation.getSeatNumbers();
            bus.removeSeatRegistration(seats);
            // bus.addRegistrationsFromQueue();
        }

        // Step 2: Remove reservation from Customer
        Customer customer = Repository.getInstance().getCustomerMap().get(reservation.getCustomerId());
        if (customer != null) {
            customer.cancelReservation(reservationId);
        }

        // Step 3: Remove from global reservation list and map
        ReservationList.delete(node);
        ReservationRefSearchMap.delete(reservationId);

        System.out.println("Reservation " + reservationId + " successfully cancelled.");
    }

}
