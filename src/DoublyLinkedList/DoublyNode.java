package DoublyLinkedList;

import Model.Reservation;

public class DoublyNode {
    public Reservation data;
    public DoublyNode prev;
    public DoublyNode next;

    DoublyNode(Reservation data) {
        this.data = data;
        prev = next = null;
    }
}
