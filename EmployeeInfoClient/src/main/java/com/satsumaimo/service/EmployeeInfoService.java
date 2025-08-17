package com.satsumaimo.service;

import com.satsumaimo.webservice.Employee;
import com.satsumaimo.webservice.EmployeeInfoWS;
import com.satsumaimo.webservice.EmployeeInfoWSService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeInfoService {
    private final EmployeeInfoWS employeeInfoWS = (new EmployeeInfoWSService()).getEmployeeInfoWSPort();

    public List<Employee> createRandomEmployees(int numberOfEmployees) {
        return employeeInfoWS.createRandomEmployees(numberOfEmployees);
    }

    public String updateEmployee(Employee employee) {
        return employeeInfoWS.updateEmail(employee);
    }
}
