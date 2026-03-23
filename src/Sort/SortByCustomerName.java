package Sort;

import DoublyLinkedList.*;
import HashMap.MyHashMap;
import Model.Customer;
import Model.Reservation;

// Merge Sort reservations by Customer Name
public class SortByCustomerName {

    public static DoublyLinkedList mergeSortByCustomerName(DoublyLinkedList list, MyHashMap<String, Customer> customerMap) {
        if (list.head == null || list.head.next == null) return list;

        DoublyNode middle = getMiddle(list.head);
        DoublyNode nextOfMiddle = middle.next;
        middle.next = null;

        DoublyLinkedList leftList = new DoublyLinkedList();
        leftList.head = list.head;

        DoublyLinkedList rightList = new DoublyLinkedList();
        rightList.head = nextOfMiddle;

        DoublyLinkedList left = mergeSortByCustomerName(leftList, customerMap);
        DoublyLinkedList right = mergeSortByCustomerName(rightList, customerMap);

        return mergeByName(left, right, customerMap);
    }

    private static DoublyLinkedList mergeByName(DoublyLinkedList left, DoublyLinkedList right, MyHashMap<String, Customer> customerMap) {
        DoublyLinkedList result = new DoublyLinkedList();

        DoublyNode leftNode = left.head;
        DoublyNode rightNode = right.head;

        while (leftNode != null && rightNode != null) {
            Customer c1 = customerMap.get(((Reservation) leftNode.data).getCustomerId());
            Customer c2 = customerMap.get(((Reservation) rightNode.data).getCustomerId());

            if (c1.getCustomerName().compareToIgnoreCase(c2.getCustomerName()) <= 0) {
                result.insert((Reservation) leftNode.data);
                leftNode = leftNode.next;
            } else {
                result.insert((Reservation) rightNode.data);
                rightNode = rightNode.next;
            }
        }

        while (leftNode != null) {
            result.insert((Reservation) leftNode.data);
            leftNode = leftNode.next;
        }

        while (rightNode != null) {
            result.insert((Reservation) rightNode.data);
            rightNode = rightNode.next;
        }

        return result;
    }

    private static DoublyNode getMiddle(DoublyNode head) {
        if (head == null) return null;

        DoublyNode slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
}
