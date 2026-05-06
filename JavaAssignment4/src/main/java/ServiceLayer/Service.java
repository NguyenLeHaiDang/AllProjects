/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ServiceLayer;

import DomainLayer.Student;
import Exceptions.StudentNotFoundException;
import RepositoryLayer.Repository;
import java.util.List;

/**
 *
 * @author ADMIN
 */
public class Service {
    private Repository repo = new Repository();
    public List<Student> getAllStudents() {
    return repo.getAll();
}
    public void addStudent(Student s) {
        repo.add(s);
    }

    public void listStudents() {
        for (Student s : repo.getAll()) {
            System.out.println(s);
        }
    }
    public Student findStudentById(int id) throws StudentNotFoundException {
    return repo.getAll().stream()
            .filter(s -> s.getStudentId() == id)
            .findFirst()
            .orElseThrow(() ->
                new StudentNotFoundException("Student with ID " + id + " not found.")
            );
}

    public void deleteStudentById(int id) throws StudentNotFoundException {
    boolean removed = repo.getAll().removeIf(s -> s.getStudentId() == id);
    if (!removed) {
        throw new StudentNotFoundException("Student with ID " + id + " not found.");
    }
    repo.saveToFile(); 
}

public List<Student> getStudentsByCourse(String course) {
    return repo.getAll().stream()
            .filter(s -> s.getCourse().equalsIgnoreCase(course))
            .toList();
}
public void saveAllChanges() {
        repo.saveToFile();
    }
}
