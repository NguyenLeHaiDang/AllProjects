/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package BinarySearch;
/**
 *
 * @author ADMIN
 */
import java.util.Scanner;

public class BinarySearch {
    public static int BinarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        int comp = 0;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            comp++;
            if (arr[mid] == target) {
                System.out.println("Number of comparisons: " + comp);
                return mid;
            } 
            else if (arr[mid] < target) {
                comp++;
                left = mid + 1;
            } 
            else {
                comp++;
                right = mid - 1;
            }
        }
        System.out.println("Number of comparisons: " + comp);
        return -1;
    }
    public static int Validate(Scanner sc, String message) {
        System.out.print(message);
        while (!sc.hasNextInt()) {
            System.out.print("Enter an integer: ");
            sc.next();
        }
        return sc.nextInt();
    }
    public static boolean isSorted(int[] arr) {
    for (int i = 1; i < arr.length; i++) {
        if (arr[i] < arr[i - 1]) {
            return false;
        }
    }
    return true;
}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Validate(sc, "Enter number of elements: ");
        int[] array = new int[n];
        while (true) {
        System.out.println("Enter the sorted array elements:");
        for (int i = 0; i < n; i++) {
            array[i] = Validate(sc, " ");
        }
        if (isSorted(array)) {
            break;
    }   else {
            System.out.println("Please enter array sorted in ascending order.\n");
    }
        }
        System.out.print("Array entered: ");
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();
        int target = Validate(sc, "Enter target value: ");
        int result = BinarySearch(array, target);
        if (result != -1) {
            System.out.println("Target found at index: " + result);
        } else {
            System.out.println("Result: -1");
        }
    }
}

    

