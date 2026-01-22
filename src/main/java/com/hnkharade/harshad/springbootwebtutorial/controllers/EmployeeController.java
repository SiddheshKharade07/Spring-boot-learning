package com.hnkharade.harshad.springbootwebtutorial.controllers;

import com.hnkharade.harshad.springbootwebtutorial.dto.EmployeeDTO;
import com.hnkharade.harshad.springbootwebtutorial.entities.EmployeeEntity;
import com.hnkharade.harshad.springbootwebtutorial.services.EmployeeService;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "employees")
public class EmployeeController {

    private final EmployeeService employeeService;
    private final ModelMapper modelMapper;

    public EmployeeController(EmployeeService employeeService, ModelMapper modelMapper) {
        this.employeeService = employeeService;
        this.modelMapper = modelMapper;
    }

    @GetMapping(path = "/{employeeId}")
    public EmployeeDTO getEmployee(@PathVariable Long employeeId) {
        return employeeService.getEmployeeById(employeeId);
    }

    @GetMapping
    public List<EmployeeDTO> getAllEmployees() {
        return employeeService.findAll();
    }

    @PostMapping
    public EmployeeDTO createNewEmployee(@RequestBody EmployeeDTO inputEmployee) {
        return employeeService.save(inputEmployee);
    }

    @PutMapping
    public String updateEmployeeId() {
        return "Hello from put mapping (updateEmployeeId)";
    }
}
