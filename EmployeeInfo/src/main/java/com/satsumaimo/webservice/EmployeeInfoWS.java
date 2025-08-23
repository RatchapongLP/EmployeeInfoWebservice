package com.satsumaimo.webservice;

import com.satsumaimo.entity.Employee;
import jakarta.jws.WebService;

import java.util.ArrayList;
import java.util.List;

@WebService
public class EmployeeInfoWS {
    // TODO: move the business logic into the service layer
    public static final List<Employee> allEmployees;

    static {
        allEmployees = new ArrayList<>();
        allEmployees.add(new Employee(1, "Ryoma", "Echizen", "ryoma@hotmail.com"));
        allEmployees.add(new Employee(2, "Fuji", "Shuzuke", "fuji_apple@gmail.com"));
        allEmployees.add(new Employee(3, "Nio", "Mazaharu", "jokertrickster@nobody.com"));
    }
    // TODO: change all the arg0 in wsdl

    // TODO: add logging
    public List<Employee> getAllEmployees() {
        return List.copyOf(allEmployees);
    }

    // TODO: add logging
    public Employee getEmployee(int id) {
        for (Employee employee : allEmployees) {
            if (employee.getId() == id) {
                return employee;
            }
        }
        // TODO: return error instead?
        return null;
    }

    // TODO: should the exception be caught or not in the CRUD operations?

    // TODO: add logging
    public boolean addEmployee(Employee employee) {
        System.out.println("addEmployee: requested to add employee " + employee);
        isValidEmployee(employee);

        for (Employee existingEmployee : allEmployees) {
            if (existingEmployee.getId() == employee.getId() || isMatchedEmployeeName(existingEmployee, employee)) {
                return false;
            }
        }
        allEmployees.add(employee);
        return true;
    }

    // TODO: not foolproof in the case of manually added bad id (< 1) to the database
    public boolean updateEmployee(Employee employee) {
        System.out.println("updateEmployee: requested to update employee: " + employee);
        isValidEmployee(employee);

        int matchedEmployeeId = 0;
        Employee existingEmployee;
        for (int i = 0; i < allEmployees.size(); i++) {
            existingEmployee = allEmployees.get(i);

            // Save the matched id but don't rush updating it before checking duplicates
            if (existingEmployee.getId() == employee.getId()) {
                System.out.println("found a matched employee, saving the id");
                matchedEmployeeId = i;
            }
            // Check the query data if it has duplicates
            if (existingEmployee.getId() != employee.getId() && isMatchedEmployeeName(existingEmployee, employee)) {
                System.out.println("found a duplicate employee name");
                System.out.println("aborting...");
                matchedEmployeeId = 0;
                break;
            }
        }

        if (matchedEmployeeId > 0) {
            allEmployees.set(matchedEmployeeId, employee);
            System.out.println("successfully updated the employee");
            return true;
        }

        System.out.println("no update occurs");
        return false;
    }

    /**
     * Delete the employee with the matching {@code id}, {@code firstName} and {@code lastName}, ignoring case.
     * @param employee the employee data to be deleted from the database
     * @return {@code true} if the deletion succeed
     */
    public boolean deleteEmployee(Employee employee) {
        System.out.println("deleteEmployee: requested to delete employee: " + employee);
        isValidEmployee(employee);

        int matchedEmployeeId = 0;
        Employee existingEmployee;
        for (int i = 0; i < allEmployees.size(); i++) {
            existingEmployee = allEmployees.get(i);

            // Save the matched id but don't rush deleting it before checking duplicates
            if (existingEmployee.getId() == employee.getId() && isMatchedEmployeeName(existingEmployee, employee)) {
                System.out.println("found a matched employee, saving the id");
                matchedEmployeeId = i;
            }

            // Check the query data if it has duplicates
            if (existingEmployee.getId() != employee.getId() && isMatchedEmployeeName(existingEmployee, employee)) {
                System.out.println("found a duplicate employee name");
                System.out.println("aborting...");
                matchedEmployeeId = 0;
                break;
            }
        }

        if (matchedEmployeeId > 0) {
            allEmployees.remove(matchedEmployeeId);
            System.out.println("successfully deleted the employee");
            return true;
        }

        System.out.println("no deletion occurs");
        return false;
    }

    private boolean isValidEmployee(Employee employee) {
        boolean isValid = employee.getId() > 0 &&
                employee.getFirstName() != null && !employee.getFirstName().isBlank() &&
                employee.getLastName() != null && !employee.getLastName().isBlank() &&
                employee.getEmail() != null && !employee.getEmail().isBlank();

        if (isValid) System.out.println("valid employee");
        else System.out.println("invalid employee");

        return isValid;
    }

    private boolean isMatchedEmployeeName(Employee employee1, Employee employee2) {
        return employee1.getFirstName().equalsIgnoreCase(employee2.getFirstName()) &&
                employee1.getLastName().equalsIgnoreCase(employee2.getLastName());
    }
}
