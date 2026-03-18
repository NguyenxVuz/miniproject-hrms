package hrms;

import hrms.manager.AttendanceManager;
import hrms.manager.EmployeeManager;
import hrms.model.Attendance;
import hrms.model.Employee;
import hrms.model.FullTimeEmployee;
import hrms.model.PartTimeEmployee;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class HRMSApp {
    private final EmployeeManager employeeManager;
    private final AttendanceManager attendanceManager;
    private final Scanner sc;

    public HRMSApp() {
        employeeManager = new EmployeeManager();
        attendanceManager = new AttendanceManager();
        sc = new Scanner(System.in);
    }

    public void start() {
    employeeManager.loadFromFile("employees.dat");
    attendanceManager.loadFromFile("attendance.dat");

    int choice;
    do {
        System.out.println("\n========== HRMS MENU ==========");
        System.out.println("1. Add employee");
        System.out.println("2. Update employee");
        System.out.println("3. Remove employee");
        System.out.println("4. Find employee by ID");
        System.out.println("5. Find employees by name");
        System.out.println("6. View all employees");
        System.out.println("7. Record attendance");
        System.out.println("8. Update attendance");
        System.out.println("9. View attendance history");
        System.out.println("10. Calculate working days / absence / overtime");
        System.out.println("11. Save data");
        System.out.println("0. Exit");
        System.out.print("Choose: ");

        choice = Integer.parseInt(sc.nextLine());

        switch (choice) {
            case 1:
                addEmployee();
                break;
            case 2:
                updateEmployee();
                break;
            case 3:
                removeEmployee();
                break;
            case 4:
                findEmployeeByID();
                break;
            case 5:
                findEmployeesByName();
                break;
            case 6:
                viewAllEmployees();
                break;
            case 7:
                recordAttendance();
                break;
            case 8:
                updateAttendance();
                break;
            case 9:
                viewAttendanceHistory();
                break;
            case 10:
                calculateAttendanceSummary();
                break;
            case 11:
                saveAllData();
                break;
            case 0:
                saveAllData();
                System.out.println("Exit program.");
                break;
            default:
                System.out.println("Invalid choice.");
                break;
        }
    } while (choice != 0);
}

    private void addEmployee() {
        System.out.print("Enter employee ID: ");
        String id = sc.nextLine();

        if (employeeManager.findEmployeeByID(id) != null) {
            System.out.println("Duplicate employee ID.");
            return;
        }

        System.out.print("Enter full name: ");
        String name = sc.nextLine();

        System.out.print("Enter department: ");
        String department = sc.nextLine();

        System.out.print("Enter job title: ");
        String jobTitle = sc.nextLine();

        System.out.print("Enter date of joining (yyyy-mm-dd): ");
        LocalDate doj = LocalDate.parse(sc.nextLine());

        System.out.print("Enter status (Active/Inactive): ");
        String status = sc.nextLine();

        System.out.print("Enter employment type (1. Full-time, 2. Part-time): ");
        int type = Integer.parseInt(sc.nextLine());

        Employee e;
        if (type == 1) {
            System.out.print("Enter basic salary: ");
            double basicSalary = Double.parseDouble(sc.nextLine());
            System.out.print("Enter allowance: ");
            double allowance = Double.parseDouble(sc.nextLine());

            e = new FullTimeEmployee(id, name, department, jobTitle, doj, basicSalary, status, allowance);
        } else {
            System.out.print("Enter hourly rate: ");
            double hourlyRate = Double.parseDouble(sc.nextLine());

            e = new PartTimeEmployee(id, name, department, jobTitle, doj, hourlyRate, status);
        }

        if (employeeManager.addEmployee(e)) {
            System.out.println("Added employee successfully.");
        } else {
            System.out.println("Failed to add employee.");
        }
    }

    private void updateEmployee() {
        System.out.print("Enter employee ID to update: ");
        String id = sc.nextLine();

        Employee oldEmp = employeeManager.findEmployeeByID(id);
        if (oldEmp == null) {
            System.out.println("Employee not found.");
            return;
        }

        System.out.print("Enter new full name: ");
        String name = sc.nextLine();

        System.out.print("Enter new department: ");
        String department = sc.nextLine();

        System.out.print("Enter new job title: ");
        String jobTitle = sc.nextLine();

        System.out.print("Enter new date of joining (yyyy-mm-dd): ");
        LocalDate doj = LocalDate.parse(sc.nextLine());

        System.out.print("Enter new status: ");
        String status = sc.nextLine();

        Employee updated;
        if (oldEmp instanceof FullTimeEmployee) {
            System.out.print("Enter new basic salary: ");
            double basicSalary = Double.parseDouble(sc.nextLine());
            System.out.print("Enter new allowance: ");
            double allowance = Double.parseDouble(sc.nextLine());

            updated = new FullTimeEmployee(id, name, department, jobTitle, doj, basicSalary, status, allowance);
        } else {
            System.out.print("Enter new hourly rate: ");
            double hourlyRate = Double.parseDouble(sc.nextLine());

            updated = new PartTimeEmployee(id, name, department, jobTitle, doj, hourlyRate, status);
        }

        if (employeeManager.updateEmployee(id, updated)) {
            System.out.println("Updated employee successfully.");
        } else {
            System.out.println("Failed to update employee.");
        }
    }

    private void removeEmployee() {
        System.out.print("Enter employee ID to remove: ");
        String id = sc.nextLine();

        if (employeeManager.removeEmployee(id)) {
            System.out.println("Removed employee successfully.");
        } else {
            System.out.println("Employee not found.");
        }
    }

    private void findEmployeeByID() {
        System.out.print("Enter employee ID: ");
        String id = sc.nextLine();

        Employee e = employeeManager.findEmployeeByID(id);
        if (e != null) {
            System.out.println(e);
            System.out.println("Calculated salary: " + e.calculateMonthlySalary(
                    LocalDate.now().getMonthValue(),
                    LocalDate.now().getYear()
            ));
        } else {
            System.out.println("Employee not found.");
        }
    }

    private void findEmployeesByName() {
        System.out.print("Enter employee name keyword: ");
        String keyword = sc.nextLine();

        List<Employee> result = employeeManager.findEmployeesByName(keyword);
        if (result.isEmpty()) {
            System.out.println("No employees found.");
        } else {
            for (Employee e : result) {
                System.out.println(e);
            }
        }
    }

    private void viewAllEmployees() {
        List<Employee> list = employeeManager.getAllEmployees();
        if (list.isEmpty()) {
            System.out.println("No employees in system.");
            return;
        }

        for (Employee e : list) {
            System.out.println(e);
        }
    }

    private void recordAttendance() {
        System.out.print("Enter employee ID: ");
        String employeeID = sc.nextLine();

        if (employeeManager.findEmployeeByID(employeeID) == null) {
            System.out.println("Employee does not exist.");
            return;
        }

        System.out.print("Enter date (yyyy-mm-dd): ");
        LocalDate date = LocalDate.parse(sc.nextLine());

        System.out.print("Enter status (Present/Absent/Leave): ");
        String status = sc.nextLine();

        System.out.print("Enter overtime hours: ");
        int overtime = Integer.parseInt(sc.nextLine());

        if (attendanceManager.recordAttendance(employeeID, date, status, overtime)) {
            System.out.println("Recorded attendance successfully.");
        } else {
            System.out.println("Failed to record attendance.");
        }
    }

    private void updateAttendance() {
        System.out.print("Enter employee ID: ");
        String employeeID = sc.nextLine();

        System.out.print("Enter date to update (yyyy-mm-dd): ");
        LocalDate date = LocalDate.parse(sc.nextLine());

        System.out.print("Enter new status: ");
        String status = sc.nextLine();

        System.out.print("Enter new overtime hours: ");
        int overtime = Integer.parseInt(sc.nextLine());

        if (attendanceManager.updateAttendance(employeeID, date, status, overtime)) {
            System.out.println("Updated attendance successfully.");
        } else {
            System.out.println("Attendance record not found.");
        }
    }

    private void viewAttendanceHistory() {
        System.out.print("Enter employee ID: ");
        String employeeID = sc.nextLine();

        List<Attendance> list = attendanceManager.getAttendanceHistory(employeeID);
        if (list.isEmpty()) {
            System.out.println("No attendance history found.");
        } else {
            for (Attendance a : list) {
                System.out.println(a);
            }
        }
    }

    private void calculateAttendanceSummary() {
        System.out.print("Enter employee ID: ");
        String employeeID = sc.nextLine();

        System.out.print("Enter month: ");
        int month = Integer.parseInt(sc.nextLine());

        System.out.print("Enter year: ");
        int year = Integer.parseInt(sc.nextLine());

        int workingDays = attendanceManager.getTotalWorkingDays(employeeID, month, year);
        int absenceDays = attendanceManager.getTotalAbsenceDays(employeeID, month, year);
        int overtimeHours = attendanceManager.getTotalOvertimeHours(employeeID, month, year);

        System.out.println("Working days: " + workingDays);
        System.out.println("Absence days: " + absenceDays);
        System.out.println("Overtime hours: " + overtimeHours);
    }

    private void saveAllData() {
        employeeManager.saveToFile("employees.dat");
        attendanceManager.saveToFile("attendance.dat");
    }
}