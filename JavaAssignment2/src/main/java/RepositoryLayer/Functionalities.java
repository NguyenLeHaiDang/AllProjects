/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RepositoryLayer;

import DomainLayer.Employee;
import Exceptions.EmployeeNotFoundException;
import Exceptions.InvalidEmployeeDataException;
import PresentationLayer.Validation;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class Functionalities {
    private List<Employee> employees = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);
    public void addEmployeeUI() {
        int id = Validation.getUniqueId(sc, "Enter Employee ID: ", employees);
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        String email = Validation.getValidEmail(sc, "Enter Email: ");
        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();
        int age = Validation.getValidInt(sc, "Enter Age: ");
        System.out.print("Enter Department: ");
        String department = sc.nextLine();
        Employee newEmployee = new Employee(id, name, email, phone, age, department);
        employees.add(newEmployee);
        System.out.println("Employee added successfully!");
    }

    public void listEmployeesUI() {
        System.out.println("\n--- Employee List ---");
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
        } else {
            employees.forEach(e -> System.out.println("ID: " + e.getId() + 
                    " | Name: " + e.getName() 
                    + " | Email: " + e.getEmailAddress()+ 
                    " | Department: " + e.getDepartment()));
        }
    }

    public void searchEmployeeUI() {
    try {
        int id = Validation.getValidInt(sc, "Enter ID to search: ");
        Employee found = employees.stream()
                .filter(e -> e.getId() == id)
                .findFirst()
                .orElseThrow(() -> new EmployeeNotFoundException("Employee with ID " + id + " not found."));
        System.out.println("Result: " + found);
    } catch (EmployeeNotFoundException e) {
        System.out.println("Search error: " + e.getMessage());
    } finally {
        System.out.println("Search operation completed.");
    }
}

    public void deleteEmployeeUI() {
        int id = Validation.getValidInt(sc, "Enter Employee ID to delete: ");
        boolean removed = employees.removeIf(e -> e.getId() == id);
        if (removed) {
            System.out.println("Employee with ID " + id + " has been deleted.");
        } else {
            System.out.println("Employee not found. No deletion performed.");
        }
    }
    public void showEmployeeNamesByDepartmentUI() {
    System.out.print("Enter Department to filter by: ");
    String department = sc.nextLine();
    List<String> names = employees.stream()
            .filter(e -> e.getDepartment().equalsIgnoreCase(department)) 
            .map(Employee::getName)                               
            .toList();                                            
    System.out.println("\n--- Employees in " + department + " ---");
    if (names.isEmpty()) {
        System.out.println("No employees found in this department.");
    } else {
        names.forEach(System.out::println);
    }
}
}