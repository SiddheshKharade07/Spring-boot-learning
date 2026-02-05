package com.hnkharade.harshad.jpaTutorial;

import com.hnkharade.harshad.jpaTutorial.entities.Department;
import com.hnkharade.harshad.jpaTutorial.services.DepartmentService;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@SpringBootTest
class HospitalManagementSystemApplicationTests {
    @Autowired
    private EntityManagerFactory entityManagerFactory;

    @Autowired
    private DepartmentService departmentService;

//	@Test
//	void contextLoads() {
//	}

    @Test
    void deleteDepartmentTest() {
        departmentService.deleteDepartmentById(2L);
    }

}
