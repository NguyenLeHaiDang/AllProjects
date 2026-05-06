package payroll;

import payroll.Contractor;
import payroll.Employee;
import payroll.Intern;
import payroll.Payable;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Payable> workers = new ArrayList<>();

        workers.add(new Employee("Alice", 3000));
        workers.add(new Contractor("Bob", 20, 120));
        workers.add(new Intern("Charlie", 1000));

        for (Payable worker : workers) {
            if (worker instanceof Employee) {
                Employee e = (Employee) worker;

                System.out.print("Name: " + e.getName()+" | ");
                System.out.print("Role: " + e.getRole()+" | ");
                System.out.println("Salary: $" + worker.calculatePay());
            }
        }
    }
}
