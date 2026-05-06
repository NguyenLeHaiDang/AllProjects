package payroll;

public class Intern extends Employee{
    private double stipend;

    public Intern(String name, double stipend) {
        super(name,0);
        this.stipend = stipend;
    }
    @Override
    public String getRole() {
        return "Intern";
    }

    @Override
    public double calculatePay() {
        return stipend;
    }
}
