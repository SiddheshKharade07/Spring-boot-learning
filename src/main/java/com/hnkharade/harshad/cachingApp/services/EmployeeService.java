package com.hnkharade.harshad.cachingApp.services;

import com.hnkharade.harshad.cachingApp.dto.EmployeeDto;

public interface EmployeeService {
    EmployeeDto getEmployeeById(Long id);

    EmployeeDto createNewEmployee(EmployeeDto employeeDto);

    EmployeeDto updateEmployee(Long id, EmployeeDto employeeDto);

    void deleteEmployee(Long id);
}
