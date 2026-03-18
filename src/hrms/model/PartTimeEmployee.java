package hrms.model;

import java.time.LocalDate;

public class PartTimeEmployee extends Employee {
    private double hourlyRate;

    public PartTimeEmployee() {
        setEmploymentType("Part-time");
    }

    public PartTimeEmployee(String employeeID, String fullName, String department,
                            String jobTitle, LocalDate dateOfJoining,
                            double hourlyRate, String status) {
        super(employeeID, fullName, department, jobTitle,
                "Part-time", dateOfJoining, 0, status);
        this.hourlyRate = hourlyRate;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        if (hourlyRate >= 0) {
            this.hourlyRate = hourlyRate;
        }
    }

    @Override
    public double calculateMonthlySalary(int month, int year) {
        return hourlyRate * 80;
    }

    @Override
    public String toString() {
        return "[PartTime] " + super.toString() + ", HourlyRate=" + hourlyRate;
    }
}