
package hrms.manager;

import hrms.model.Attendance;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class AttendanceManager {
    private Map<String, List<Attendance>> attendanceRecords;

    public AttendanceManager() {
        attendanceRecords = new HashMap<>();
    }

    public boolean recordAttendance(String employeeID, LocalDate date, String status, int overtimeHours) {
        if (employeeID == null || date == null || status == null || overtimeHours < 0) {
            return false;
        }

        attendanceRecords.putIfAbsent(employeeID, new ArrayList<>());

        List<Attendance> list = attendanceRecords.get(employeeID);
        for (Attendance a : list) {
            if (a.getDate().equals(date)) {
                return false;
            }
        }

        list.add(new Attendance(employeeID, date, status, overtimeHours));
        return true;
    }

    public boolean updateAttendance(String employeeID, LocalDate date, String newStatus, int newOvertime) {
        if (employeeID == null || date == null || newStatus == null || newOvertime < 0) {
            return false;
        }

        List<Attendance> list = attendanceRecords.get(employeeID);
        if (list == null) {
            return false;
        }

        for (Attendance a : list) {
            if (a.getDate().equals(date)) {
                a.setStatus(newStatus);
                a.setOvertimeHours(newOvertime);
                return true;
            }
        }
        return false;
    }

    public List<Attendance> getAttendanceHistory(String employeeID) {
        return attendanceRecords.getOrDefault(employeeID, new ArrayList<>());
    }

    public int getTotalWorkingDays(String employeeID, int month, int year) {
        int count = 0;
        List<Attendance> list = getAttendanceHistory(employeeID);

        for (Attendance a : list) {
            if (a.getDate().getMonthValue() == month
                    && a.getDate().getYear() == year
                    && a.getStatus().equalsIgnoreCase("Present")) {
                count++;
            }
        }
        return count;
    }

    public int getTotalAbsenceDays(String employeeID, int month, int year) {
        int count = 0;
        List<Attendance> list = getAttendanceHistory(employeeID);

        for (Attendance a : list) {
            if (a.getDate().getMonthValue() == month
                    && a.getDate().getYear() == year
                    && a.getStatus().equalsIgnoreCase("Absent")) {
                count++;
            }
        }
        return count;
    }

    public int getTotalOvertimeHours(String employeeID, int month, int year) {
        int total = 0;
        List<Attendance> list = getAttendanceHistory(employeeID);

        for (Attendance a : list) {
            if (a.getDate().getMonthValue() == month
                    && a.getDate().getYear() == year) {
                total += a.getOvertimeHours();
            }
        }
        return total;
    }

    public void saveToFile(String fileName) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(attendanceRecords);
            System.out.println("Saved attendance data successfully.");
        } catch (IOException e) {
            System.out.println("Error saving attendance data: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void loadFromFile(String fileName) {
        File file = new File(fileName);
        if (!file.exists()) {
            System.out.println("Attendance file not found. Starting with empty records.");
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            attendanceRecords = (Map<String, List<Attendance>>) ois.readObject();
            System.out.println("Loaded attendance data successfully.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading attendance data: " + e.getMessage());
        }
    }
}