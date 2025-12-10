class Node {
    int data;
    Node next;
    Node(int d) { data = d; }
}

class LinkedList {
    Node head;

    // Insert at end
    void insert(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;
        while (temp.next != null)
            temp = temp.next;

        temp.next = newNode;
    }

    // Delete a value
    void delete(int key) {
        if (head != null && head.data == key) {
            head = head.next;
            return;
        }

        Node temp = head;
        while (temp != null && temp.next != null && temp.next.data != key)
            temp = temp.next;

        if (temp != null && temp.next != null)
            temp.next = temp.next.next;
    }

    // Traversal
    void traverse() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.insert(10);
        ll.insert(20);
        ll.insert(30);
        ll.delete(20);
        ll.traverse();
    }
}
