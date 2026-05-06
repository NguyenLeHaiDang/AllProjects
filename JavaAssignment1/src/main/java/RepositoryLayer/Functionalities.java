/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RepositoryLayer;

import DomainLayer.Student;
import PresentationLayer.Validation;
import ServiceLayer.Service;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
/**
 *
 * @author ADMIN
 */
public class Functionalities {
    private List<Student> students = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);
    public void addStudentUI() {
        int id = Validation.getValidInt(sc, "Enter Student ID: ");
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        int age = Validation.getValidInt(sc, "Enter Age: ");
        System.out.print("Enter Grade: ");
        double grade = sc.nextDouble();
        Student newStudent = new Student(id, name, age, grade);
        students.add(newStudent);
        System.out.println("Student added successfully!");
    }

    public void listStudentsUI() {
        System.out.println(" Student List ");
        for (Student s : students) {
            System.out.println("ID: " + s.getId() + " | Name: " + s.getName() + " | Grade: " + s.getGrade());
        } 
    }

    public void searchStudentUI() {
        int id = Validation.getValidInt(sc, "Enter Student ID to search: ");
        Student foundStudent = null;
        for (Student s : students) {
            if (s.getId() == id) {
                foundStudent = s;
                break;
            }
        }

        if (foundStudent != null) {
            System.out.println("Found: " + foundStudent.getName() + " (Age: " + foundStudent.getAge() + ")");
        } else {
            System.out.println("Student not found.");
        } 
    }

    public void deleteStudentUI() {
        int id = Validation.getValidInt(sc, "Enter Student ID to delete: ");
        Student studentToDelete = null;
        for (Student s : students) {
            if (s.getId() == id) {
                studentToDelete = s;
                break;
            }
        }
        if (studentToDelete != null) {
            students.remove(studentToDelete);
            System.out.println("Student with ID " + id + " has been deleted.");
        } else {
            System.out.println("Student not found. No deletion performed.");
        }
    }
}

