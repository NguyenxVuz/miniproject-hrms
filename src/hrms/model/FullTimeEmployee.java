package hrms.model;

import java.time.LocalDate;

public class FullTimeEmployee extends Employee {
    private double allowance;

    public FullTimeEmployee() {
        setEmploymentType("Full-time");
    }

    public FullTimeEmployee(String employeeID, String fullName, String department,
                            String jobTitle, LocalDate dateOfJoining,
                            double basicSalary, String status, double allowance) {
        super(employeeID, fullName, department, jobTitle,
                "Full-time", dateOfJoining, basicSalary, status);
        this.allowance = allowance;
    }

    public double getAllowance() {
        return allowance;
    }

    public void setAllowance(double allowance) {
        if (allowance >= 0) {
            this.allowance = allowance;
        }
    }

    @Override
    public double calculateMonthlySalary(int month, int year) {
        return getBasicSalary() + allowance;
    }

    @Override
    public String toString() {
        return "[FullTime] " + super.toString() + ", Allowance=" + allowance;
    }
}