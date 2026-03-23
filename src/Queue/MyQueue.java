package Queue;

public class MyQueue {
    QueueNode head, tail;

    public MyQueue() {
        head = tail = null;
    }

    public void enqueue(String data) {
        QueueNode node = new QueueNode(data);

        if(tail == null) {
            head = tail = node;
            return;
        }
        tail.next = node;
        tail = node;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public String dequeue() {
        if(isEmpty()) {
            System.out.println("No outbreak reports found!");
            return null;
        }
        String data = head.data;
        head = head.next;
        return data;
    }

    public void remove(String data) {
        if (isEmpty() || data == null) return;

        // Normalize input
        String target = data.trim().toLowerCase();

        // Case 1: Data is at head
        if (head.data != null && head.data.trim().toLowerCase().equals(target)) {
            head = head.next;
            if (head == null) {
                tail = null;
            }
            return;
        }

        // Case 2: Traverse and find the node
        QueueNode current = head;
        while (current.next != null) {
            String nextData = current.next.data;
            if (nextData != null && nextData.trim().toLowerCase().equals(target)) {
                current.next = current.next.next;

                // If we removed the tail node, update tail
                if (current.next == null) {
                    tail = current;
                }
                return;
            }
            current = current.next;
        }
    }

    public String peek() {
        if(head == null) return null;
        return head.data;
    }
}
