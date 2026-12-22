package Arrays;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Arrayss arr = new Arrayss();
        int[] numbers = {1, 2, 3, 4, 5, 6, 8, 10, 9, 7};
        Arrays.sort(numbers);
        // arr.Traversal(numbers);

        int[] numbers2 = new int[3];
        arr.input(numbers2);
        // arr.ReverseTraversal(numbers);
        // arr.Traversal2(numbers);
        // arr.update(numbers, 6, 7);
        // arr.delete(numbers, 2);
        // int result = arr.LinearSreach(numbers, 6);
        int result = arr.BinarySearch(numbers, 0, numbers.length - 1, 9);

        if (result != -1) {
            System.out.println("Value found at index :" + result);
        } else {
            System.out.println("Value not found");
        }

        // arr.Traversal(numbers);
        arr.Traversal(numbers2);

        // System.out.println(Arrays.toString(numbers));
    }
}