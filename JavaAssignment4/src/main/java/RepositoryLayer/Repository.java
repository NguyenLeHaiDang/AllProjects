/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RepositoryLayer;

import DomainLayer.Student;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author ADMIN
 */
public class Repository {
    private static final String FILE_PATH = "students.csv";
    private List<Student> students = new ArrayList<>();
    
    public Repository() {
        loadFromFile();
    }

    public void add(Student s) {
        students.add(s);
        saveToFile();
    }

    public List<Student> getAll() {
        return students;
    }

    public void saveToFile() {
    try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_PATH))) {
        for (Student s : students) {
            pw.println(
                s.getStudentId() + "," +
                s.getFirstName() + "," +
                s.getLastName() + "," +
                s.getDateOfBirth().getTime() + "," +
                s.getGender() + "," +
                s.getEmail() + "," +
                s.getPhone() + "," +
                s.getCourse() + "," +
                s.getYearOfStudy() + "," +
                s.getGpa()
            );
        }
    } catch (IOException e) {
        System.out.println("Error saving students to file.");
    }
}

    private void loadFromFile() {
    File file = new File(FILE_PATH);
    if (!file.exists()) return;
    try (BufferedReader br = new BufferedReader(new FileReader(file))) {
        String line;
        while ((line = br.readLine()) != null) {
            String[] d = line.split(",");
            if (d.length != 10) continue;
            Student s = new Student(
                Integer.parseInt(d[0]),
                d[1],
                d[2],
                new Date(Long.parseLong(d[3])),
                d[4],
                d[5],
                d[6],
                d[7],
                Integer.parseInt(d[8]),
                Float.parseFloat(d[9])
            );
            students.add(s);
        }
    } catch (Exception e) {
        System.out.println("Error loading students from file.");
    }
}
}