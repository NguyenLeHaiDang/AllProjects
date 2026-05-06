package payroll;

public class Employee  implements Payable{
    protected String name;
    protected double monthlySalary;
    public Employee(String name, double monthlySalary) {
        this.name = name;
        this.monthlySalary = monthlySalary;
    }
    public String getName() {
        return name;
    }
    public String getRole(){
        return "Employee";
    }

    @Override
    public double calculatePay() {
        return monthlySalary;
    }
}
