package com.hnkharade.harshad.TestingApp.controllers;

import com.hnkharade.harshad.TestingApp.dto.EmployeeDto;
import com.hnkharade.harshad.TestingApp.entities.Employee;
import com.hnkharade.harshad.TestingApp.repositories.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;


class EmployeeControllerTestIT extends AbstractIntegrationTest {

    @Autowired
    private EmployeeRepository employeeRepository;

    private Employee testEmployee;
    private EmployeeDto testEmployeeDto;

    @BeforeEach
    void setUp() {
        testEmployee = Employee.builder()
                .name("Siddhesh")
                .salary(1000000L)
                .email("siddhesh@gmail.com")
                .build();

        testEmployeeDto = EmployeeDto.builder()
                .name("Siddhesh")
                .salary(1000000L)
                .email("siddhesh@gmail.com")
                .build();
        employeeRepository.deleteAll();
    }

    @Test
    void testGetEmployeeByID_Success() {
        Employee savedEmployee = employeeRepository.save(testEmployee);
        testEmployeeDto.setId(testEmployee.getId());
        webTestClient.get()
                .uri("/employees/{id}", savedEmployee.getId())
                .exchange()
                .expectStatus().isOk()
                .expectBody(EmployeeDto.class)
                .value(employeeDto -> {
                    assertThat(employeeDto.getEmail()).isEqualTo(savedEmployee.getEmail());
                    assertThat(employeeDto.getName()).isEqualTo(savedEmployee.getName());
                    assertThat(employeeDto.getId()).isEqualTo(savedEmployee.getId());
                    assertThat(employeeDto.equals(testEmployeeDto)).isEqualTo(true);
                });
    }

    @Test
    void testGetEmployeeById_Failure() {
        webTestClient.get()
                .uri("/employees/1")
                .exchange()
                .expectStatus().isNotFound();
    }

    @Test
    void testCreateNewEmployee_WhenEmployeeAlreadyExists_ThenThrowException() {
        employeeRepository.save(testEmployee);

        webTestClient.post()
                .uri("/employees")
                .bodyValue(testEmployeeDto)
                .exchange()
                .expectStatus().is5xxServerError();
    }

    @Test
    void testCreateNewEmployee_WhenEmployeeDoesNotExists_ThenCreateEmployee() {
        webTestClient.post()
                .uri("/employees")
                .bodyValue(testEmployeeDto)
                .exchange()
                .expectStatus().isCreated()
                .expectBody()
                .jsonPath("$.email").isEqualTo(testEmployee.getEmail())
                .jsonPath("$.name").isEqualTo(testEmployee.getName());
    }

    @Test
    void testUpdateEmployee_WhenEmployeeDoesNotExists_ThenThrowException() {
        webTestClient.put()
                .uri("/employee/1")
                .bodyValue(testEmployeeDto)
                .exchange()
                .expectStatus().isNotFound();
    }

    @Test
    void testUpdateEmployee_WhenAttemptingToUpdateEmail_ThenThrowException() {
        Employee saveEmployee = employeeRepository.save(testEmployee);
        testEmployeeDto.setEmail("harshad@gmail.com");

        webTestClient.put()
                .uri("/employees/{id}", saveEmployee.getId())
                .bodyValue(testEmployeeDto)
                .exchange()
                .expectStatus().is5xxServerError();
    }

    @Test
    void testUpdateEmployee_WhenEmployeeExists_ThenUpdateEmployee() {
        Employee savedEmployee = employeeRepository.save(testEmployee);
        testEmployeeDto.setName("Harshad");
        testEmployeeDto.setSalary(1200000L);

        webTestClient.put()
                .uri("/employees/{id}", savedEmployee.getId())
                .bodyValue(testEmployeeDto)
                .exchange()
                .expectStatus().isOk()
                .expectBody(EmployeeDto.class)
                .value(employeeDto -> {
                    assertThat(employeeDto.getId()).isEqualTo(savedEmployee.getId());
                    assertThat(employeeDto.getEmail()).isEqualTo(savedEmployee.getEmail());
                });
    }

    @Test
    void testDeleteEmployee_WhenEmployeeDoesNotExists_ThenThrowException() {
        webTestClient.delete()
                .uri("/employees/1")
                .exchange()
                .expectStatus().isNotFound();
    }

    @Test
    void testDeleteEmployee_WhenEmployeeExistsById_ThenDeleteEmployee() {
        Employee savedEmployee = employeeRepository.save(testEmployee);

        webTestClient.delete()
                .uri("/employees/{id}", savedEmployee.getId())
                .exchange()
                .expectStatus().isNoContent()
                .expectBody(Void.class);

        webTestClient.delete()
                .uri("/employees/{id}", savedEmployee.getId())
                .exchange()
                .expectStatus().isNotFound();
    }
}