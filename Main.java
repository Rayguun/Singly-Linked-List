public class Main {
    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();

        // 1. Append values
        System.out.println("Appending values: 5, 2, 9, 1");
        list.append(5);
        list.append(2);
        list.append(9);
        list.append(1);
        list.print();

        // 2. Prepend
        System.out.println("After prepend(7):");
        list.prepend(7);
        list.print();

        // 3. Insert After
        System.out.println("After insertAfter(5, 8):");
        list.insertAfter(5, 8);
        list.print();

        // 4. Insert Before
        System.out.println("After insertBefore(9, 6):");
        list.insertBefore(9, 6);
        list.print();

        // 5. Delete
        System.out.println("After delete(2):");
        list.delete(2);
        list.print();

        // 6. Remove last
        System.out.println("After remove():");
        list.remove();
        list.print();

        // 7. Search
        System.out.println("Search(8): " + list.search(8));
        System.out.println("Search(100): " + list.search(100));

        // 8. Length
        System.out.println("Length of list: " + list.length());

        // 9. Check if empty
        System.out.println("Is list empty? " + list.isEmpty());

        // 10. Sort
        System.out.println("After sort():");
        list.sort();
        list.print();
    }
}