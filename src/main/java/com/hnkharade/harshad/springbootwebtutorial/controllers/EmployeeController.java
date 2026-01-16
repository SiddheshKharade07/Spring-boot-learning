package com.hnkharade.harshad.springbootwebtutorial.controllers;

import com.hnkharade.harshad.springbootwebtutorial.dto.EmployeeDTO;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping(path = "employees")
public class EmployeeController {
//    @GetMapping(path = "/")
//    public String getSuperSecretMessage() {
//        return "secrete message: 48484df8dsf5";
//    }

    @GetMapping(path = "/{employeeId}")
    public EmployeeDTO getEmployee(@PathVariable Long employeeId) {
        return new EmployeeDTO(employeeId, "Siddhesh", "hnkharade@gmail.com", 21, LocalDate.of(2026, 7, 3), true);
    }

    @GetMapping
    public String getEmployeeAge(@RequestParam Integer age) {
        return "Hi age " + age;
    }

    @PostMapping
    public EmployeeDTO createNewEmployee(@RequestBody EmployeeDTO inputEmployee) {
        inputEmployee.setId(121L);
        return inputEmployee;
    }

    @PutMapping
    public String updateEmployeeId() {
        return "Hello from put mapping (updateEmployeeId)";
    }
}
