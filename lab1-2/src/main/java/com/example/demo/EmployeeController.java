package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    private final Employee employee;

    @Autowired
    public EmployeeController(Employee employee) {
        this.employee = employee;
    }

    @GetMapping("/employee")
    public String getEmployee() {
        return employee.getInfo();
    }

    @GetMapping("/employee/car")
    public String getCar() {
        return employee.getCar().toString();
    }

    @GetMapping("/employee/pet")
    public String getPet() {
        return employee.getPet().toString();
    }
}