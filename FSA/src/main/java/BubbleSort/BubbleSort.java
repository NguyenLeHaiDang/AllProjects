/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package BubbleSort;

/**
 *
 * @author ADMIN
 */
import java.util.Scanner;
/* Bubble Sort has O(n²) time complexity in the worst case because of how its nested loops 
operate and how many comparisons are required when the array is in the most unfavorable order. 
In the worst case, the array is reverse-sorted. In this situation, every comparison results in 
a swap and the algorithm must complete all passes without early termination. */
public class BubbleSort {
    public static int[] readArray(Scanner sc) {
        int n;
        while (true) {
            System.out.print("Enter number of elements: ");
            if (sc.hasNextInt()) {
                n = sc.nextInt();
                if (n > 0) break;
                else System.out.println("Invalid input. Please enter an integer larger than 0.");
            } else {
                System.out.println("Invalid input. Please enter an integer larger than 0.");
                sc.next();
            }
        }
        int[] arr = new int[n];
        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            while (!sc.hasNextInt()) {
                System.out.println("Invalid input. Enter an integer:");
                sc.next();
            }
            arr[i] = sc.nextInt();
        }
        return arr;
    }
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        int comp = 0;
        int swaps = 0;
        boolean swap;
        for (int i = 0; i < n - 1; i++) {
            swap = false;
            for (int j = 0; j < n - i - 1; j++) {
                comp++;
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swaps++;
                    swap = true;
                }
            }
            System.out.print("After iteration " + (i + 1) + ": ");
            printArray(arr);
            if (!swap) {
                System.out.println("Array sorted.");
                break;
            }
        }
        System.out.println("\nFinal sorted array:");
        printArray(arr);
        System.out.println("\nTotal comparisons: " + comp);
        System.out.println("Total swaps: " + swaps);
    }
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = readArray(sc);
        System.out.println("\nOriginal array:");
        printArray(arr);
        bubbleSort(arr);
    }
}

