package SinglyLinkedList;

public class Main {
    public static void main(String[] args) {
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();

        System.out.println("Is empty initially? " + list.isEmpty());
        System.out.println("Size initially: " + list.size());

        list.addFirst(10);
        list.addFirst(20);
        list.addFirst(30);

        System.out.println("Size after adding 3 elements: " + list.size());
        System.out.println("Is empty now? " + list.isEmpty());
        System.out.println("First element: " + list.getFirst());

        System.out.println("Removed first: " + list.removeFirst());
        System.out.println("New first element: " + list.getFirst());
        System.out.println("Size after removing one: " + list.size());

        System.out.println("Removed second: " + list.removeFirst());
        System.out.println("Removed third: " + list.removeFirst());
        System.out.println("Removed from empty list: " + list.removeFirst());
        System.out.println("Is empty at the end? " + list.isEmpty());
    }
}