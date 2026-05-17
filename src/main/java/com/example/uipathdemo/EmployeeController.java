package com.example.uipathdemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    @GetMapping("/employee")
    public String getEmployee() {
        return "Employee Created Successfully from Java API";
    }

    @PostMapping("/employee")
    public String createEmployee(@RequestBody String employeeName) {
        return "Employee " + employeeName + " created successfully from Java API";
    }

}
