package hrms.model;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class Employee implements Serializable {
    private String employeeID;
    private String fullName;
    private String department;
    private String jobTitle;
    private String employmentType;
    private LocalDate dateOfJoining;
    private double basicSalary;
    private String status;

    public Employee() {
    }

    public Employee(String employeeID, String fullName, String department,
                    String jobTitle, String employmentType,
                    LocalDate dateOfJoining, double basicSalary, String status) {
        this.employeeID = employeeID;
        this.fullName = fullName;
        this.department = department;
        this.jobTitle = jobTitle;
        this.employmentType = employmentType;
        this.dateOfJoining = dateOfJoining;
        this.basicSalary = basicSalary;
        this.status = status;
    }

    public String getEmployeeID() {
        return employeeID;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        if (fullName != null && !fullName.trim().isEmpty()) {
            this.fullName = fullName.trim();
        }
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        if (department != null && !department.trim().isEmpty()) {
            this.department = department.trim();
        }
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        if (jobTitle != null && !jobTitle.trim().isEmpty()) {
            this.jobTitle = jobTitle.trim();
        }
    }

    public String getEmploymentType() {
        return employmentType;
    }

    protected void setEmploymentType(String employmentType) {
        if (employmentType != null && !employmentType.trim().isEmpty()) {
            this.employmentType = employmentType.trim();
        }
    }

    public LocalDate getDateOfJoining() {
        return dateOfJoining;
    }

    public void setDateOfJoining(LocalDate dateOfJoining) {
        if (dateOfJoining != null) {
            this.dateOfJoining = dateOfJoining;
        }
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(double basicSalary) {
        if (basicSalary >= 0) {
            this.basicSalary = basicSalary;
        }
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status != null && !status.trim().isEmpty()) {
            this.status = status.trim();
        }
    }

    public abstract double calculateMonthlySalary(int month, int year);

    @Override
    public String toString() {
        return "EmployeeID=" + employeeID
                + ", FullName=" + fullName
                + ", Department=" + department
                + ", JobTitle=" + jobTitle
                + ", EmploymentType=" + employmentType
                + ", DateOfJoining=" + dateOfJoining
                + ", BasicSalary=" + basicSalary
                + ", Status=" + status;
    }
}