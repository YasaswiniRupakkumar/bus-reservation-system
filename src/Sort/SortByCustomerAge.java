package Sort;

import DoublyLinkedList.DoublyNode;
import HashMap.MyHashMap;
import Model.Customer;
import Model.Reservation;

// Sort reservations based on customer age
public class SortByCustomerAge {

    public static void quickSortByCustomerAge(DoublyNode low, DoublyNode high, MyHashMap<String, Customer> customerMap) {
        if (low != null && high != null && low != high && low != high.next) {
            DoublyNode partitionNode = partition(low, high, customerMap);
            quickSortByCustomerAge(low, partitionNode.prev, customerMap);
            quickSortByCustomerAge(partitionNode.next, high, customerMap);
        }
    }

    private static DoublyNode partition(DoublyNode low, DoublyNode high, MyHashMap<String, Customer> customerMap) {
        Reservation pivotRes = (Reservation) high.data;
        int pivotAge = customerMap.get(pivotRes.getCustomerId()).getAge();

        DoublyNode i = low.prev;

        for (DoublyNode j = low; j != high; j = j.next) {
            int age = customerMap.get(((Reservation) j.data).getCustomerId()).getAge();
            if (age <= pivotAge) {
                i = (i == null) ? low : i.next;
                swapData(i, j);
            }
        }

        i = (i == null) ? low : i.next;
        swapData(i, high);

        return i;
    }

    private static void swapData(DoublyNode a, DoublyNode b) {
        Reservation temp = a.data;
        a.data = b.data;
        b.data = temp;
    }
}
