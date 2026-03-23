package Display;

import Model.Bus;
import HashMap.*;
import Model.*;
import DoublyLinkedList.*;
import Repository.Repository;

public class DisplayAll {
    static MyHashMap<String, Bus> busMap = Repository.getInstance().getBusMap();
    static MyHashMap<String, Customer> customerMap = Repository.getInstance().getCustomerMap();
    static DoublyLinkedList reservationList = Repository.getInstance().getReservationList();

    public static void displayAllBuses() {
        System.out.println("=== All Buses ===");
        for (Bus bus : busMap.getAll()) {
            System.out.println(bus.toString());
        }
    }

    public static void displayAllCustomers() {
        System.out.println("=== All Customers ===");
        for (Customer customer : customerMap.getAll()) {
            System.out.println(customer.toString());
        }
    }

    public static void displayAllReservations() {
        System.out.println("=== All Reservations ===");
        DoublyNode current = reservationList.head; // Assuming these methods exist
        while (current != null) {
            System.out.println(current.data.toString());
            current = current.next;
        }
    }
}
