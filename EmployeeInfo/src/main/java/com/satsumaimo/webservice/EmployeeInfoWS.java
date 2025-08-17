package com.satsumaimo.webservice;

import com.satsumaimo.entity.Employee;
import jakarta.jws.WebService;

import java.util.ArrayList;
import java.util.List;

@WebService
public class EmployeeInfoWS {
    public List<Employee> createRandomEmployees(int numberOfEmployees) {
        System.out.println("createRandomEmployees: requested to create employees of total " + numberOfEmployees + " persons.");
        List<Employee> employeeList = new ArrayList<>();
        for (int i = 1; i <= numberOfEmployees; i++) {
            employeeList.add(new Employee("John" + i, "Doe" + i, "John" + i + "Doe" + i + "@outlook.com"));
        }
        return employeeList;
    }
    public String updateEmail(Employee employee) {
        System.out.println("updateEmail: requested to update employee: " + employee);
        return employee.getEmail();
    }
}
