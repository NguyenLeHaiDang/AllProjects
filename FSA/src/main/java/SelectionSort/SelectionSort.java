/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package SelectionSort;

/**
 *
 * @author ADMIN
 */

public class SelectionSort {
    public static int[] SelectionSort(int[] arr) {
        int n = arr.length;
        int swap = 0;
        int comp = 0;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                comp++;
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                int temp = arr[i];
                arr[i] = arr[minIndex];
                arr[minIndex] = temp;
                swap++;
            }
        }
        return new int[]{swap, comp};
    }
    public static void main(String[] args) {
        int[][] TestArrays = {
            {12, 4, 9, 1, 7},
            {34, -2, 45, 0, 11, 9, 27, -8},
            {5, 5, 5},
            {90, 12, 33, 45, 2, 8, 77, 1, 19, 50},
            {42},
            {-15, -3, -22, 0, 7, 4},
            {18, 3, 91, 44, 27, 6, 0, -9, 55, 32, 11, 2},
            {100, 50, 25, 75},
            {7, 14, 21, 3, 6, 9, 12, 18, 1},
            {-1, 200, 45, 0, 89, 23, 10},
            {9, 8, 7, 6, 5, 4, 3, 2, 1}
};
for (int i = 0; i < TestArrays.length; i++) {
    int[] arr = TestArrays[i];
    System.out.println("Test case " + (i + 1));
    System.out.print("Original array: ");
    PrintArray(arr);
    int[] result = SelectionSort(arr);
    int swaps = result[0];
    int comps = result[1];
    System.out.print("Sorted array: ");
    PrintArray(arr);
    System.out.println("Number of swaps performed: " + swaps);
    System.out.println("Number of comparisons made: " + comps);
    System.out.println();
}
    }
    public static void PrintArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
/* 
Big-O analysis:
- Best case: O(n²)
- Average case: O(n²)
- Worst case: O(n²)
Why all cases are O(n²):
Selection Sort always scans the remaining unsorted portion of the array to find the minimum element. 
Even if the array is already sorted, it still performs the same number of comparisons.
Why Selection Sort is inefficient for large datasets:
- It always performs a quadratic number of comparisons, regardless of input order.
- It does not take advantage of already-sorted or partially-sorted data.
- As n increases, the number of comparisons grows rapidly, making it much slower than other algorithms like Merge Sort or Quick Sort.
Small test cases: {12, 4, 9, 1, 7} / {5, 5, 5} / {100, 50, 25, 75} / {42}
Medium test cases: {-15, -3, -22, 0, 7, 4} / {-1, 200, 45, 0, 89, 23, 10} / {34, -2, 45, 0, 11, 9, 27, -8}
Large test cases: {90, 12, 33, 45, 2, 8, 77, 1, 19, 50} / {18, 3, 91, 44, 27, 6, 0, -9, 55, 32, 11, 2}  / {7, 14, 21, 3, 6, 9, 12, 18, 1} / {9, 8, 7, 6, 5, 4, 3, 2, 1}
Why descending order is the worst case:
Selection Sort always scans the entire unsorted portion to find the smallest element and it performs this scan regardless of input order.
However, in a descending array, the smallest element is always at the end so every pass requires a swap and early termination is impossible.
*/


