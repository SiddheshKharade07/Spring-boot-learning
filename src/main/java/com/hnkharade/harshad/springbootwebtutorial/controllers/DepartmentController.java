package com.hnkharade.harshad.springbootwebtutorial.controllers;

import com.hnkharade.harshad.springbootwebtutorial.dto.DepartmentDTO;
import com.hnkharade.harshad.springbootwebtutorial.dto.EmployeeDTO;
import com.hnkharade.harshad.springbootwebtutorial.exceptions.ResourceNotFoundException;
import com.hnkharade.harshad.springbootwebtutorial.services.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping(path = "/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    //    Get all departments
    @GetMapping
    public ResponseEntity<List<DepartmentDTO>> getAllDepartments() {
        return ResponseEntity.ok(departmentService.getAllDepartments());
    }


    //    Get department by departmentID
    @GetMapping(path = "{departmentId}")
    public ResponseEntity<DepartmentDTO> getDepartmentById(@PathVariable Long departmentId) {
        Optional<DepartmentDTO> departmentDTO = departmentService.getDepartmentById(departmentId);
        return departmentDTO.map(departmentDTO1 -> ResponseEntity.ok(departmentDTO1)).orElseThrow(() -> new ResourceNotFoundException("Department not fond with ID: " + departmentId));
    }

    //    Add new department
    @PostMapping
    public ResponseEntity<DepartmentDTO> addNewDepartment(@RequestBody @Valid DepartmentDTO inputDepartment) {
        DepartmentDTO savedDepartment = departmentService.addNewDepartment(inputDepartment);
        return new ResponseEntity<>(savedDepartment, HttpStatus.CREATED);
    }

    //    Update department by departmentID (POST)
    @PutMapping(path = "/{departmentId}")
    public ResponseEntity<DepartmentDTO> updatedDepartmentById(@PathVariable Long departmentId, @RequestBody @Valid DepartmentDTO updates) {
        return ResponseEntity.ok(departmentService.updatedDepartmentById(departmentId, updates));
    }



//    Update department by departmentID (PATCH)
    @PatchMapping(path = "/{departmentId}")
    public ResponseEntity<DepartmentDTO> updatePartialDepartmentById(@PathVariable Long departmentId, @RequestBody @Valid Map<String, Object> updates) {
        return ResponseEntity.ok(departmentService.updatePartialDepartmentById(departmentId, updates));
    }


//    Delete department by departmentID
    @DeleteMapping(path = "/{departmentId}")
    public ResponseEntity<Boolean> deleteDepartmentById(@PathVariable Long departmentId) {
        return ResponseEntity.ok(departmentService.deleteDeartmentById(departmentId));
    }
}
