/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RepositoryLayer;

import DomainLayer.Employee;
import Exceptions.EmployeeNotFoundException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ADMIN
 */
public class Repository {
    private List<Employee> employees = new ArrayList<>();
    public Repository() {
        
    }
    public void save(Employee employee) {
        employees.add(employee);
    }

    public List<Employee> findAll() {
        return new ArrayList<>(employees); 
    }

    public Employee findById(int id) {
    return employees.stream()
            .filter(employee -> employee.getId() == id)
            .findFirst()
            .orElseThrow(() -> new EmployeeNotFoundException("Employee with ID " + id + " not found."));
}
    public void deleteById(int id) {
    Employee employeeToDelete = employees.stream()
            .filter(employee -> employee.getId() == id)
            .findFirst()
            .orElseThrow(() -> new EmployeeNotFoundException("Cannot delete: ID " + id + " not found."));
    employees.remove(employeeToDelete);
}
}
