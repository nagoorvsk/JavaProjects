package LinkedList;

class Node {
    int val;
    Node next;

    Node(int val) {
        this.val = val;
        this.next = null;
    }
}

class MyLinkedList {
    private Node head;

    // Insert at the beginning: O(1)
    public void addFirst(int val) {
        Node newNode = new Node(val);
        newNode.next = head;
        head = newNode;
    }

    // Insert at the end: O(n)
    public void addLast(int val) {
        Node newNode = new Node(val);
        if (head == null) {
            head = newNode;
            return;
        }
        Node curr = head;
        while (curr.next != null) {
            curr = curr.next;
        }
        curr.next = newNode;
    }

    // Delete first occurrence of a value: O(n)
    public void delete(int val) {
        if (head == null) return;

        // If the head node itself holds the value
        if (head.val == val) {
            head = head.next;
            return;
        }

        Node curr = head;
        while (curr.next != null && curr.next.val != val) {
            curr = curr.next;
        }

        if (curr.next != null) {
            curr.next = curr.next.next;
        }
    }

    // Search for a value: O(n)
    public boolean contains(int val) {
        Node curr = head;
        while (curr != null) {
            if (curr.val == val) return true;
            curr = curr.next;
        }
        return false;
    }

    // Print the list: O(n)
    public void print() {
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.val + " -> ");
            curr = curr.next;
        }
        System.out.println("null");
    }
}

public class LinkedListDemo {
    public static void main(String[] args) {
        MyLinkedList list = new MyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.addFirst(5);

        list.print(); // 5 -> 10 -> 20 -> 30 -> null

        list.delete(20);
        list.print(); // 5 -> 10 -> 30 -> null

        System.out.println("Contains 30: " + list.contains(30)); // true
    }
}