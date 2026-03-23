package Search;

import DoublyLinkedList.DoublyNode;
import Model.Bus;
import HashMap.*;
import Model.Customer;
import Model.Reservation;
import Repository.Repository;
import DoublyLinkedList.*;

import java.util.*;

public class Search {

    // Updated to List<Bus> to allow multiple buses per route
    private static final MyHashMap<List<String>, List<Bus>> BusSearchMap = Repository.getInstance().getBusSearchMap();
    private static final MyHashMap<String, Bus> BusMap = Repository.getInstance().getBusMap();
    private static final MyHashMap<String, Customer> CustomerMap = Repository.getInstance().getCustomerMap();
    private static final DoublyLinkedList ReservationList = Repository.getInstance().getReservationList();
    private static final MyHashMap<String, DoublyNode> ReservationRefSearchMap =  Repository.getInstance().getReservationRefSearchMap();

    // Search buses by start and end location
    public static List<Bus> searchBuses(String startLocation, String endLocation) {
        List<String> routeKey = Arrays.asList(startLocation.toLowerCase(), endLocation.toLowerCase());
        List<Bus> buses = BusSearchMap.get(routeKey);

        if (buses != null && !buses.isEmpty()) {
            System.out.println("Buses Found for route " + startLocation + " → " + endLocation + ":");
            for (Bus bus : buses) {
                System.out.println(" - " + bus);
            }
        } else {
            System.out.println("No buses found for route: " + startLocation + " → " + endLocation);
        }

        return buses;
    }

    // Search bus by ID
    public static Bus searchBusById(String busId) {
        return searchBusByIdHelper(busId, true);
    }

    // Search bus by ID
    public static Bus searchBusByIdHelper(String busId, boolean doPrint) {
        Bus bus = BusMap.get(busId);
        if (bus != null) {
            if(doPrint) {
                System.out.println("Bus Found: " + bus);
            }
        } else {
            System.out.println("No bus found with ID: " + busId);
        }
        return bus;
    }

    // Search customer by ID
    public static Customer searchCustomerById(String customerId) {
        return searchCustomerByIdHelper(customerId, true);
    }

    // Search customer by ID
    public static Customer searchCustomerByIdHelper(String customerId, boolean doPrint) {
        Customer customer = CustomerMap.get(customerId);
        if (customer != null) {
            if (doPrint) {
                System.out.println("Customer Found: " + customer);
            }
        } else {
            System.out.println("No customer found with ID: " + customerId);
        }
        return customer;
    }

    // Search reservation by ID
    public static Reservation searchReservationById(String reservationId) {
        return searchReservationByIdHelper(reservationId, true);
    }

    // Search reservation by ID
    public static Reservation searchReservationByIdHelper(String reservationId, boolean doPrint) {
        DoublyNode node = ReservationRefSearchMap.get(reservationId);
        if (node != null && node.data instanceof Reservation) {
            Reservation reservation = (Reservation) node.data;
            if(doPrint) {
                System.out.println("Reservation Found: " + reservation);
            }
            return reservation;
        } else {
            System.out.println("No reservation found with ID: " + reservationId);
            return null;
        }
    }
}
