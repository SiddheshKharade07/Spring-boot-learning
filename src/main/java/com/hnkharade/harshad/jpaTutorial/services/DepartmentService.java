package com.hnkharade.harshad.jpaTutorial.services;

import com.hnkharade.harshad.jpaTutorial.entities.Department;
import com.hnkharade.harshad.jpaTutorial.repositories.DepartmentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DepartmentService {
    private final DepartmentRepository departmentRepository;

    @Transactional
    public void deleteDepartmentById(Long id) {
        departmentRepository.findById(id).orElseThrow();
        departmentRepository.deleteById(id);
    }

    @Transactional
    public Department findDepartmentById(Long id) {
       Department department = departmentRepository.findById(id).orElseThrow();
       return department;
    }
}
