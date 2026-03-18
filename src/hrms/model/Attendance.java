package hrms.model;

import java.io.Serializable;
import java.time.LocalDate;

public class Attendance implements Serializable {
    private String employeeID;
    private LocalDate date;
    private String status;
    private int overtimeHours;

    public Attendance(String employeeID, LocalDate date, String status, int overtimeHours) {
        this.employeeID = employeeID;
        this.date = date;
        this.status = status;
        this.overtimeHours = overtimeHours;
    }

    public String getEmployeeID() {
        return employeeID;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status != null && !status.trim().isEmpty()) {
            this.status = status.trim();
        }
    }

    public int getOvertimeHours() {
        return overtimeHours;
    }

    public void setOvertimeHours(int overtimeHours) {
        if (overtimeHours >= 0) {
            this.overtimeHours = overtimeHours;
        }
    }

    @Override
    public String toString() {
        return "EmployeeID=" + employeeID
                + ", Date=" + date
                + ", Status=" + status
                + ", OvertimeHours=" + overtimeHours;
    }
}