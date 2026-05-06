/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package LinearSearch;
/**
 *
 * @author ADMIN
 */
import java.util.Scanner;

public class LinearSearch {
    public static int Validate(Scanner sc, String message) {
        System.out.print(message);
        while (!sc.hasNextInt()) {
            System.out.print("Please enter an integer: ");
            sc.next();
        }
        return sc.nextInt();
    }
    public static int LinearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int[] array = new int[10];
        System.out.println("Enter 10 integers:");
        for (int i = 0; i < 10; i++) {
            array[i] = Validate(sc," ");
        }
        System.out.print("Array entered: ");
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();
        int target = Validate(sc, "Enter target value:");
        int result = LinearSearch(array, target);
        if (result != -1) {
            System.out.println("Target found at index: " + result);
        } else {
            System.out.println("aResult: -1");
        }
    }
}
