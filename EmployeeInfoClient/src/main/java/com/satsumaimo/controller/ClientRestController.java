package com.satsumaimo.controller;

import com.satsumaimo.service.EmployeeInfoService;
import com.satsumaimo.webservice.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("rest/v1")
public class ClientRestController {
    private final EmployeeInfoService employeeInfoService;

    @Autowired
    public ClientRestController(EmployeeInfoService employeeInfoService) {
        this.employeeInfoService = employeeInfoService;
    }

    @GetMapping("create-employees")
    public List<Employee> createRandomEmployees(@RequestParam int numberOfEmployees) {
        System.out.println("GET: ClientRestController.createRandomEmployees(" + numberOfEmployees + ")");
        return employeeInfoService.createRandomEmployees(numberOfEmployees);
    }

    @PostMapping("update-employee")
    public String updateEmployee(@RequestBody Employee employee) {
        System.out.println("POST: ClientRestController.updateEmployee(" + employee + ")");
        return employeeInfoService.updateEmployee(employee);
    }
}
