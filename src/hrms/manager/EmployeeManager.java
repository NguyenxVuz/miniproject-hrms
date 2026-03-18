package hrms.manager;

import hrms.model.Employee;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeManager {
    private List<Employee> employees;

    public EmployeeManager() {
        employees = new ArrayList<>();
    }

    public boolean addEmployee(Employee e) {
        if (e == null || findEmployeeByID(e.getEmployeeID()) != null) {
            return false;
        }
        employees.add(e);
        return true;
    }

    public boolean updateEmployee(String id, Employee updated) {
        if (id == null || updated == null) {
            return false;
        }

        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getEmployeeID().equalsIgnoreCase(id)) {
                employees.set(i, updated);
                return true;
            }
        }
        return false;
    }

    public boolean removeEmployee(String id) {
        Employee e = findEmployeeByID(id);
        if (e != null) {
            employees.remove(e);
            return true;
        }
        return false;
    }

    public Employee findEmployeeByID(String id) {
        if (id == null) return null;

        for (Employee e : employees) {
            if (e.getEmployeeID().equalsIgnoreCase(id)) {
                return e;
            }
        }
        return null;
    }

    public List<Employee> findEmployeesByName(String name) {
        List<Employee> result = new ArrayList<>();
        if (name == null) return result;

        for (Employee e : employees) {
            if (e.getFullName().toLowerCase().contains(name.toLowerCase())) {
                result.add(e);
            }
        }
        return result;
    }

    public List<Employee> getAllEmployees() {
        return employees;
    }

    public void saveToFile(String fileName) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(employees);
            System.out.println("Saved employee data successfully.");
        } catch (IOException e) {
            System.out.println("Error saving employee data: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void loadFromFile(String fileName) {
        File file = new File(fileName);
        if (!file.exists()) {
            System.out.println("Employee file not found. Starting with empty list.");
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            employees = (List<Employee>) ois.readObject();
            System.out.println("Loaded employee data successfully.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading employee data: " + e.getMessage());
        }
    }
}