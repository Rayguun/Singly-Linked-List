public class SinglyLinkedList {
    private Node head;

    public SinglyLinkedList() {
        head = null;
    }

    // Places the new value at the tail of the list.
    public void append(Object value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    // Places the value at the head of the list.
    public void prepend(Object value) {
        Node newNode = new Node(value);
        newNode.next = head; // Point to the current head
        head = newNode;      // Update head to the new node
    }

    // Puts the value after the given node.
    public void insertAfter(Object target, Object value) {
        Node current = head;
        while (current != null) {
            if (current.data.equals(target)) {
                Node newNode = new Node(value);
                newNode.next = current.next;
                current.next = newNode;
                return;
            }
            current = current.next;
        }
        System.out.println("Target value not found: " + target);
    }

    // Places the value before the given node
    public void insertBefore(Object target, Object value) {
        Node newNode = new Node(value);

        if (head != null && head.data.equals(target)) {
            newNode.next = head;
            head = newNode;
            return;
        }

        Node current = head;
        while (current != null && current.next != null) {
            if (current.next.data.equals(target)) {
                newNode.next = current.next;
                current.next = newNode;
                return;
            }
            current = current.next;
        }

        System.out.println("Target value not found: " + target);
    }

    // Deletes the first node that has the given value
    public void delete(Object value) {
        if (head == null) return;

        if (head.data.equals(value)) {
            head = head.next;
            return;
        }

        Node current = head;
        while (current.next != null) {
            if (current.next.data.equals(value)) {
                current.next = current.next.next;
                return;
            }
            current = current.next;
        }
        System.out.println("Value not found: " + value);
    }

    // Removes the last node of the list
    public void remove() {
        if (head == null) return;

        if (head.next == null) {
            head = null;
            return;
        }

        Node current = head;
        while (current.next.next != null) {
            current = current.next;
        }
        current.next = null;
    }

    // Searches for the given value and returns true if it exists
    public boolean search(Object value) {
        Node current = head;
        while (current != null) {
            if (current.data.equals(value)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    // Returns the length of the linked list
    public int length() {
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    // Checks if the list is empty
    public boolean isEmpty() {
        return head == null;
    }

    /*
     * This sort() function uses the Bubble Sort algorithm.
     * It repeatedly traverses the linked list, compares adjacent nodes,
     * and swaps their data if they are in the wrong order.
     * The process continues until the entire list is sorted.
     */
    public void sort() {
        if (head == null || head.next == null) return;

        boolean swapped;
        do {
            swapped = false;
            Node current = head;
            while (current.next != null) {
                // Cast to Comparable to allow comparison
                Comparable currentData = (Comparable) current.data;
                Comparable nextData = (Comparable) current.next.data;

                if (currentData.compareTo(nextData) > 0) {
                    Object temp = current.data;
                    current.data = current.next.data;
                    current.next.data = temp;
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
    }

    // Prints the linked list
    public void print() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println();
    }

    // Inner Node class
    private class Node {
        Object data;
        Node next;

        Node(Object data) {
            this.data = data;
            this.next = null;
        }
    }
}