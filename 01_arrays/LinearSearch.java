// Linear Search

public class LinearSearch {
    public static void main(String[] args) {
        // Example # 1 Find the index of a target value in an array using linear search

        // int[] arr = { 12, 5, 8, 20, 3, 15 };
        // int target = 20;
        // int index = -1;

        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] == target) {
        // index = i;
        // break;
        // }
        // }

        // Example # 2 Find the index of a target value in an array using linear search

        // int[] arr = { 10, 25, 30, 45, 50 };
        // int target = 45;
        // int index = -1;

        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] == target) {
        // index = i;
        // break;
        // }
        // }

        // Example # 3 Find the index of a target value in an array using linear search

        // int[] arr = { 10, 25, 30, 45, 50 };
        // int target = 100;
        // int index = -1;

        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] == target) {
        // index = i;
        // break;
        // }
        // }

        // Example # 4 Find the index of a target value in an array using linear search
        // without break statement

        // int[] arr = { 5, 10, 15, 20, 15, 25 };
        // int target = 15;
        // int index = -1;

        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] == target) {
        // index = i;
        // }
        // }

        // System.out.println(index);

        // Example # 5 print all the indexes of a target value in an array using
        // linearsearch

        int[] arr = { 5, 10, 15, 20, 15, 25 };
        int target = 15;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                System.out.println("Element found at index: " + i);
            }
        }

    }
}