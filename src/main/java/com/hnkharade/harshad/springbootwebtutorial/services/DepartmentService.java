package com.hnkharade.harshad.springbootwebtutorial.services;

import com.hnkharade.harshad.springbootwebtutorial.dto.DepartmentDTO;
import com.hnkharade.harshad.springbootwebtutorial.entities.DepartmentEntity;
import com.hnkharade.harshad.springbootwebtutorial.exceptions.ResourceNotFoundException;
import com.hnkharade.harshad.springbootwebtutorial.repositories.DepartmentRepository;
import com.hnkharade.harshad.springbootwebtutorial.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.data.util.ReflectionUtils;
import org.springframework.web.bind.annotation.PathVariable;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DepartmentService {

    private final EmployeeRepository employeeRepository;
    private DepartmentRepository departmentRepository;
    private final ModelMapper modelMapper;

//    Constructor Dependency Injection
    public DepartmentService(DepartmentRepository departmentRepository, ModelMapper modelMapper, EmployeeRepository employeeRepository) {
        this.departmentRepository = departmentRepository;
        this.modelMapper = modelMapper;
        this.employeeRepository = employeeRepository;
    }

//    Fetch List of all departments from the database
    public List<DepartmentDTO> getAllDepartments() {
        return departmentRepository.findAll()
                .stream()
                .map(departmentEntity -> modelMapper.map(departmentEntity, DepartmentDTO.class))
                .collect(Collectors.toList());
    }

//    Fetch department by ID
    public Optional<DepartmentDTO> getDepartmentById(Long departmentId) {
        return departmentRepository.findById(departmentId).map(departmentEntity -> modelMapper.map(departmentEntity, DepartmentDTO.class));
    }

//    Creates new department
    public DepartmentDTO addNewDepartment(DepartmentDTO inputDepartment) {
        DepartmentEntity savedDepartment = departmentRepository.save(modelMapper.map(inputDepartment, DepartmentEntity.class));
        return modelMapper.map(savedDepartment, DepartmentDTO.class);
    }

//    updates department by ID
    public DepartmentDTO updatedDepartmentById(Long departmentId, DepartmentDTO inputDepartment) {
        isExistByDepartmentId(departmentId);
        DepartmentEntity departmentEntity = modelMapper.map(inputDepartment, DepartmentEntity.class);
        departmentEntity.setId(departmentId);
        DepartmentEntity savedDepartment = departmentRepository.save(departmentEntity);
        return modelMapper.map(savedDepartment, DepartmentDTO.class);
    }

//    Updates specific fields of department by ID
    public DepartmentDTO updatePartialDepartmentById(Long departmentId, Map<String, Object> updates) {
        isExistByDepartmentId(departmentId);

        DepartmentEntity departmentEntity = departmentRepository.findById(departmentId).get();
        updates.forEach((field, value) -> {
            Field fieldToBeUpdated = ReflectionUtils.getRequiredField(DepartmentEntity.class, field);
            fieldToBeUpdated.setAccessible(true);
            try {
                fieldToBeUpdated.set(departmentEntity, value);
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        });

        return modelMapper.map(departmentRepository.save(departmentEntity), DepartmentDTO.class);

    }

//    Deletes department by ID
    public Boolean deleteDeartmentById(@PathVariable Long departmentId) {
        isExistByDepartmentId(departmentId);
        departmentRepository.deleteById(departmentId);
        return true;
    }

//    Checks whether department exists or not
    public void isExistByDepartmentId(Long departmentId) {
        Boolean exists = departmentRepository.existsById(departmentId);
        if(!exists) throw new ResourceNotFoundException("Department not found with ID: " + departmentId);
    }
}
