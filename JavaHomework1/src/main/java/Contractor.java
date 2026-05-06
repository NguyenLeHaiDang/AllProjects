package payroll;

public class Contractor extends Employee {
    private double hourlyRate;
    private double payRate;

    public Contractor(String name, double hourlyRate, double payRate) {
        super(name, 0);
        this.hourlyRate = hourlyRate;
        this.payRate = payRate;
    }

    @Override
    public String getRole() {
        return "Contractor";
    }
    @Override
    public double calculatePay() {
        return payRate * hourlyRate ;
    }
}
