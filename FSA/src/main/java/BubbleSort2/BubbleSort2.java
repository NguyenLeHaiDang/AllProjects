/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package BubbleSort2;

/**
 *
 * @author ADMIN
 */
public class BubbleSort2 {
    public static int BubbleSort(int[] arr) {
        int n = arr.length;
        boolean swap;
        int comp = 0;
        for (int i = 0; i < n - 1; i++) {
            swap = false;
            for (int j = 0; j < n - i - 1; j++) {
                comp++;
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swap = true;
                }
            }
            if (!swap) {
                break;
            }
        }
        return comp;
    }
    public static void PrintArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[][] TestArrays = {
            {5, 3, 8, 4, 2, 9, 1, 10},
            {-1, 19, 5, 3, 2, 11, 47},
            {1, 2, 3, 4, 5},          
            {20, -5, 7, 3, 0, 22, 31, 92},
            {9, 9, 9, 9},
            {100},
            {15, 4, 1, 3, 9, 7, 45, 10, -8},
            {-3, -1, -7, 2, 0, 4, 19, 25},
            {1, 3, 5, 7, 9},          
            {3, 41, -77, 22, 9, 10, -3, 14},
            {10, 8, 6, 4, 2, 0}
        };
        for (int i = 0; i < TestArrays.length; i++) {
            System.out.println("Test case " + (i + 1));
            System.out.print("Original array: ");
            PrintArray(TestArrays[i]);
            int comps = BubbleSort(TestArrays[i]);
            System.out.print("Sorted array:  ");
            PrintArray(TestArrays[i]);
            System.out.println("Number of comparisons: " + comps);
            System.out.println();
        }
    }
}
/* 
Small test cases: {9, 9, 9, 9} / {100} / {1, 3, 5, 7, 9} / {1, 2, 3, 4, 5} / {10, 8, 6, 4, 2, 0}
Medium test cases: {-1, 19, 5, 3, 2, 11, 47} / {15, 4, 1, 3, 9, 7, 45, 10, -8} / {-3, -1, -7, 2, 0, 4, 19, 25}
Large test cases: {5, 3, 8, 4, 2, 9, 1, 10} / {20, -5, 7, 3, 0, 22, 31, 92} / {3, 41, -77, 22, 9, 10, -3, 14}
In the best case where the array is already sorted, bubble sort makes one full pass through the array,
performs comparisons and detects that no swaps are needed so it stops immediately.
In the average case, the elements are in random order, bubble sort must perform multiple passes through the array, comparing adjacent elements and swapping when necessary.
In the worst case, the array is sorted in descending order so every comparison results in a swap and bubble sort must complete all possible passes.
Summary of Big-O time complexity:
Best case: O(n)
Average case: O(n²)
Worst case: O(n²)
Bubble sort is inefficient for large datasets because its time complexity grows quadratically with the number of elements, leading to very slow performance. 
More efficient algorithms can achieve O(n log n) time complexity, making them far more suitable for large inputs.
*/

