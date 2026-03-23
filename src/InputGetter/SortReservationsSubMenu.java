package InputGetter;

import Repository.Repository;
import DoublyLinkedList.DoublyLinkedList;
import DoublyLinkedList.DoublyNode;
import HashMap.MyHashMap;
import Model.Customer;
import Model.Reservation;
import java.util.Scanner;

public class SortReservationsSubMenu {

    public static void showSortMenu(Scanner sc) {
        while(true) {
            System.out.println("Sort Reservations By:");
            System.out.println("1. Customer Age");
            System.out.println("2. Customer Name");
            System.out.println("3. Return to the Main menu");
            System.out.print("Select an option: ");
            String input = sc.nextLine().trim();

            DoublyLinkedList originalList = Repository.getInstance().getReservationList();
            MyHashMap<String, Customer> customerMap = Repository.getInstance().getCustomerMap();

            // Create a copy of original reservation list for sorting temporarily
            DoublyLinkedList copyList = copyReservationList(originalList);

            switch (input) {
                case "1":
                    // QuickSort by Age on the copy list
                    DoublyNode tail = getTail(copyList.head);
                    Sort.SortByCustomerAge.quickSortByCustomerAge(copyList.head, tail, customerMap);
                    System.out.println("Temporary view: Reservations sorted by customer age:");
                    displayReservations(copyList);
                    break;

                case "2":
                    // MergeSort returns a new sorted list from the copy
                    DoublyLinkedList sortedList = Sort.SortByCustomerName.mergeSortByCustomerName(copyList, customerMap);
                    System.out.println("Temporary view: Reservations sorted by customer name:");
                    displayReservations(sortedList);
                    break;

                case "3":
                    return;

                default:
                    System.out.println("Invalid option for sorting.");
                    break;
            }
        }
    }

    private static DoublyLinkedList copyReservationList(DoublyLinkedList original) {
        DoublyLinkedList copy = new DoublyLinkedList();
        DoublyNode current = original.head;
        while (current != null) {
            // Assuming Reservation is immutable or safe to share reference
            copy.insert((Reservation) current.data);
            current = current.next;
        }
        return copy;
    }

    private static DoublyNode getTail(DoublyNode node) {
        while (node != null && node.next != null) {
            node = node.next;
        }
        return node;
    }

    private static void displayReservations(DoublyLinkedList list) {
        if (list.head == null) {
            System.out.println("No reservations to display.");
            return;
        }
        DoublyNode current = list.head;
        while (current != null) {
            Reservation r = (Reservation) current.data;
            System.out.println(r);
            current = current.next;
        }
    }
}
