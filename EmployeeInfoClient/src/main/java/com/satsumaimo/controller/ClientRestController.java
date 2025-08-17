package com.satsumaimo.controller;

import com.satsumaimo.entity.Employee;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("rest/v1")
public class ClientRestController {
    @PostMapping("update-employee")
    public String updateEmployee(@RequestBody Employee employee) {

    }
}
