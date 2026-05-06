/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RepositoryLayer;

import DomainLayer.Student;
import Exceptions.StudentNotFoundException;
import PresentationLayer.Validation;
import ServiceLayer.Service;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

/**
 *
 * @author ADMIN
 */
public class Functionalities {
    private Service service;

    public Functionalities(Service service) {
        this.service = service;
    }
    private Scanner sc = new Scanner(System.in);
    
    public void addStudentUI() {
    int id = Validation.getUniqueId(sc, "Enter Student ID: ", service.getAllStudents());
    System.out.print("Enter First Name: ");
    String fName = sc.nextLine();
    System.out.print("Enter Last Name: ");
    String lName = sc.nextLine();
    Date dob = new Date();
    System.out.print("Enter Gender: ");
    String gender = sc.nextLine();
    String email = Validation.getValidEmail(sc, "Enter Email: ");
    System.out.print("Enter Phone Number: ");
    String phone = sc.nextLine();
    System.out.print("Enter Course: ");
    String course = sc.nextLine();
    int year = Validation.getValidInt(sc, "Enter Year of Study: ");
    float gpa = Validation.getValidFloat(sc, "Enter GPA: ");
    Student newStudent = new Student(id, fName, lName, dob, gender, email, phone, course, year, gpa);
    service.addStudent(newStudent);
    System.out.println("Student added successfully!");
}
    
    public void listStudentsUI() {
    List<Student> students = service.getAllStudents();
    System.out.println("\n--- Student List ---");
    if (students.isEmpty()) {
        System.out.println("No students found.");
        return;
    }
    students.forEach(s -> System.out.println(
        "ID: " + s.getStudentId() +
        " | Name: " + s.getFirstName() + " " + s.getLastName() +
        " | DOB: " + s.getDateOfBirth() +
        " | Gender: " + s.getGender() +
        " | Email: " + s.getEmail() +
        " | Phone: " + s.getPhone() +
        " | Course: " + s.getCourse() +
        " | Year: " + s.getYearOfStudy() +
        " | GPA: " + s.getGpa()
    ));
}

    public void searchStudentUI() {
    try {
        int id = Validation.getValidInt(sc, "Enter Student ID to search: ");
        Student found = service.findStudentById(id);
        System.out.println("Result:");
        System.out.println(found);
    } catch (StudentNotFoundException e) {
        System.err.println("Search error: " + e.getMessage());
    } finally {
        System.out.println("Search operation completed.");
    }
}
    
    public void deleteStudentUI() {
    try {
        int id = Validation.getValidInt(sc, "Enter Student ID to delete: ");
        service.deleteStudentById(id);
        System.out.println("Student with ID " + id + " has been deleted.");
    } catch (StudentNotFoundException e) {
        System.err.println(e.getMessage());
    }
}

    public void showStudentNamesByCourseUI() {
    System.out.print("Enter Course to filter by: ");
    String course = sc.nextLine();
    List<Student> filtered = service.getStudentsByCourse(course);
    System.out.println("\n--- Students enrolled in " + course + " ---");
    if (filtered.isEmpty()) {
        System.out.println("No students found in this course.");
    } else {
        filtered.forEach(s ->
            System.out.println(s.getFirstName() + " " + s.getLastName())
        );
    }
}
}
