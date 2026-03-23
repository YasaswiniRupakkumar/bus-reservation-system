package DoublyLinkedList;

import Model.Reservation;

public class DoublyLinkedList {
    public DoublyNode head, tail;

    public boolean isEmpty() {
        return head == null;
    }

    public DoublyNode insert(Reservation data) {
        DoublyNode node = new DoublyNode(data);

        if(head == null) {
            head = tail = node;
            return node;
        }
        node.prev = tail;
        tail.next = node;
        tail = node;
        return node;
    }

    public void insertByNode(DoublyNode node) {
        if(head == null) {
            head = tail = node;
            return;
        }
        node.prev = tail;
        tail.next = node;
        tail = node;
    }

    public void delete(DoublyNode node) {
        if(node == null) return;

        if(node.prev != null) {
            node.prev.next = node.next;
        }
        else {
            // head is the node
            head = node.next;
        }

        if(node.next != null) {
            node.next.prev = node.prev;
        }
        else {
            // noode is tail
            tail = node.prev;
        }

        node.next = null;
        node.prev = null;
    }

    public boolean deleteByReservationId(String reservationId) {
        if (head == null || reservationId == null) return false;

        DoublyNode current = head;

        while (current != null) {
            if (reservationId.equals(current.data.getReservationId())) {
                // Found the node, delete it using existing delete logic
                delete(current);
                return true; // Successfully deleted
            }
            current = current.next;
        }

        return false; // Not found
    }


    public void update(DoublyNode node, Reservation updatedObj) {
        if(node == null) return;

        node.data = updatedObj;
    }

    public void displayOldToNew() {
        if(head == null) {
            return;
        }
        DoublyNode node = head;
        while(node != null) {
            System.out.println(node.data.toString());
            node = node.next;
        }
    }

    public void displayNewToOld() {
        if(head == null) {
            return;
        }
        DoublyNode node = tail;
        while(node != null) {
            System.out.println(node.data.toString());
            node = node.prev;
        }
    }
}
