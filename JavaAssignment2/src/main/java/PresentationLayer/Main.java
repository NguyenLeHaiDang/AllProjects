/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package PresentationLayer;

import RepositoryLayer.Functionalities;
import ServiceLayer.Service;
import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class Main {
    private static Service service = new Service();
    private static Scanner sc = new Scanner(System.in);
    private static Functionalities functionalities = new Functionalities();
    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            displayMainMenu();
            if (sc.hasNextInt()) {
                int choice = sc.nextInt();
                sc.nextLine(); 
                switch (choice) {
                    case 1 -> handleAddSubMenu();
                    case 2 -> handleListSubMenu();
                    case 3 -> handleSearchSubMenu();
                    case 4 -> handleDeleteSubMenu();
                    case 5 -> handleFilterSubMenu();
                    case 0 -> running = false;
                    default -> System.out.println("Invalid option.");
                }
            } else {
                System.out.println("Please enter a valid number.");
                sc.next(); 
            }
        }
    }

    private static void displayMainMenu() {
        System.out.println("\nEmployee Management System");
        System.out.println("1. Add Employee");
        System.out.println("2. List Employees");
        System.out.println("3. Search Employee");
        System.out.println("4. Delete Employee");
        System.out.println("5. Filter Employee by Department");
        System.out.println("0. Exit");
        System.out.print("Select an option: ");
    }

    private static void handleAddSubMenu() {
        System.out.println("\nConfirm to add a employee?");
        System.out.println("1. Yes");
        System.out.println("2. Back to Main Menu");
        if (sc.nextInt() == 1) {
            functionalities.addEmployeeUI();
        }
    }

    private static void handleListSubMenu() {
        System.out.println("\nConfirm to list all employees?");
        System.out.println("1. Yes");
        System.out.println("2. Back to Main Menu");
        if (sc.nextInt() == 1) {
            functionalities.listEmployeesUI();
        }
    }

    private static void handleSearchSubMenu() {
        System.out.println("\nConfirm to search for a employee?");
        System.out.println("1. Yes");
        System.out.println("2. Back to Main Menu");
        if (sc.nextInt() == 1) {
            functionalities.searchEmployeeUI();
        }
    }
    
    private static void handleFilterSubMenu() {
        System.out.println("\nConfirm to filter employee by department?");
        System.out.println("1. Yes");
        System.out.println("2. Back to Main Menu");
        if (sc.nextInt() == 1) {
            functionalities.showEmployeeNamesByDepartmentUI();
        }
    }

    private static void handleDeleteSubMenu() {
        System.out.println("\nConfirm to delete a employee?");
        System.out.println("1. Yes");
        System.out.println("2. Back to Main Menu");
        if (sc.nextInt() == 1) {
            functionalities.deleteEmployeeUI();
        }
    }
    }
