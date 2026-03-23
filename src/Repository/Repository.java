package Repository;

import HashMap.MyHashMap;
import Model.Bus;
import Model.Customer;
import DoublyLinkedList.*;

import java.util.List;

public class Repository {
    private static Repository instance;

    // Bus hashmap  <[StartLocation, EndLocation], Bus>
    private static final MyHashMap<List<String>, List<Bus>> BusSearchMap = new MyHashMap<List<String>, List<Bus>>();

    // <BusId, Bus>
    private static final MyHashMap<String, Bus> BusMap = new MyHashMap<String, Bus>();

    // Customer HashMap <CustomerId, Customer>
    private static final MyHashMap<String, Customer> CustomerMap = new MyHashMap<String, Customer>();

    // Reservation DLL
    private static final DoublyLinkedList ReservationList = new DoublyLinkedList();

    // HashMap <ReservationId, nodeReference>
    private static final MyHashMap<String, DoublyNode> ReservationRefSearchMap = new MyHashMap<String, DoublyNode>();

    // Private constructor to prevent instantiation
    private Repository() {}

    public static synchronized Repository getInstance() {    // 4. Public access method
        if (instance == null) {
            instance = new Repository();
        }
        return instance;
    }


    public MyHashMap<List<String>, List<Bus>> getBusSearchMap() {
        return BusSearchMap;
    }

    public MyHashMap<String, Bus> getBusMap() {
        return BusMap;
    }

    public MyHashMap<String, Customer> getCustomerMap() {
        return CustomerMap;
    }

    public DoublyLinkedList getReservationList() {
        return ReservationList;
    }

    public MyHashMap<String, DoublyNode> getReservationRefSearchMap() {
        return ReservationRefSearchMap;
    }
}
