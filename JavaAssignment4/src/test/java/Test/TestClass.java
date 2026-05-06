/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Test;

import DomainLayer.Student;
import Exceptions.StudentNotFoundException;
import ServiceLayer.Service;
import java.util.Date;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 *
 * @author ADMIN
 */
public class TestClass {
    private Service service;

    @BeforeEach
    void setUp() {
    java.io.File file = new java.io.File("students.csv");
    if (file.exists()) {
        file.delete();
    }
    service = new Service(); 
}
    @Test
    void testAddStudent() {
        Student s = new Student(1, "John", "Doe", new Date(), "Male", "j@email.com", "123", "Java", 1, 3.5f);
        service.addStudent(s);
        assertEquals(1, service.getAllStudents().size(), "Student list size should be 1 after adding.");
    }

    @Test
    void testFilterByCourse() {
        service.addStudent(new Student(1, "A", "B", new Date(), "M", "a@email.com", "1", "Java", 1, 3.0f));
        service.addStudent(new Student(2, "C", "D", new Date(), "F", "c@email.com", "2", "Python", 1, 3.0f));
        
        List<Student> javaStudents = service.getAllStudents().stream()
                .filter(s -> s.getCourse().equals("Java"))
                .toList();
        assertEquals(1, javaStudents.size(), "Should only find 1 student in Java course.");
    }
    
    @Test
    void testSearchStudentNotFoundThrowsException() {
        assertThrows(StudentNotFoundException.class, () -> {
            service.findStudentById(999);
        }, "Should throw StudentNotFoundException for missing IDs.");
    }
    
    @Test
    void testPersistAndLoadData() {
        Student s = new Student(10, "Test", "User", new Date(), "O", "t@email.com", "0", "IO", 1, 4.0f);
        service.addStudent(s);
        service.saveAllChanges();
        Service newService = new Service(); 
        assertNotNull(newService.findStudentById(10), "Student should be loaded from the file on startup.");
    }
}
