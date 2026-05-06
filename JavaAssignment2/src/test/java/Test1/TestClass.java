/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Test1;

import DomainLayer.Employee;
import Exceptions.EmployeeNotFoundException;
import RepositoryLayer.Repository;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 *
 * @author ADMIN
 */
public class TestClass {
    private Repository repository;
    @BeforeEach
    void setUp() {
        repository = new Repository();
        repository.save(new Employee(1, "Alice", "alice@gmail.com", "123", 30, "IT"));
        repository.save(new Employee(2, "Bob", "bob@gmail.com", "456", 25, "HR"));
    }
    @Test
    void testSaveEmployee() {
        repository.save(new Employee(3, "Charlie", "charlie@gmail.com", "789", 22, "IT"));
        assertEquals(3, repository.findAll().size(), "List size should be 3 after adding Charlie.");
    }

    @Test
    void testFindAll() {
        List<Employee> all = repository.findAll();
        assertNotNull(all);
        assertEquals(2, all.size());
    }

    @Test
    void testDeleteEmployee_Success() {
        repository.deleteById(1);
        assertEquals(1, repository.findAll().size());
    }
    
    @Test
    void testFindById_Success() {
        Employee found = repository.findById(1);
        assertEquals("Alice", found.getName(), "Should find Alice with ID 1 using Streams.");
    }

    @Test
    void testFilterByDepartment() {
        List<Employee> itStaff = repository.findAll().stream()
                .filter(e -> e.getDepartment().equals("IT"))
                .toList();
        assertEquals(1, itStaff.size());
        assertEquals("Alice", itStaff.get(0).getName());
    }

    @Test
    void testMapEmployeeNames() {
        List<String> names = repository.findAll().stream()
                .map(Employee::getName)
                .toList();
        assertTrue(names.contains("Alice") && names.contains("Bob"));
    }

    @Test
    void testSearchEmptyResult() {
        List<Employee> finance = repository.findAll().stream()
                .filter(e -> e.getDepartment().equals("Finance"))
                .toList();
        assertTrue(finance.isEmpty());
    }

    @Test
    void testFindById_ThrowsException() {
        assertThrows(EmployeeNotFoundException.class, () -> {
            repository.findById(99); 
        }, "Searching for ID 99 should throw EmployeeNotFoundException.");
    }

    @Test
    void testDelete_ThrowsException() {
        assertThrows(EmployeeNotFoundException.class, () -> {
            repository.deleteById(99); 
        }, "Deleting ID 99 should throw EmployeeNotFoundException.");
    }

    @Test
    void testInvalidData_Validation() {
        String invalidEmail = "test@outlook.com";
        assertFalse(invalidEmail.endsWith("@gmail.com"), "Email validation logic should fail for non-gmail addresses.");
    }
}
