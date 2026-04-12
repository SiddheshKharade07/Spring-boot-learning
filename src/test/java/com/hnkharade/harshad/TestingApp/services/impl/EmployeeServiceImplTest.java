package com.hnkharade.harshad.TestingApp.services.impl;

import com.hnkharade.harshad.TestingApp.TestContainerConfiguration;
import com.hnkharade.harshad.TestingApp.dto.EmployeeDto;
import com.hnkharade.harshad.TestingApp.entities.Employee;
import com.hnkharade.harshad.TestingApp.exceptions.ResourceNotFoundException;
import com.hnkharade.harshad.TestingApp.repositories.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Import;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.*;
import static org.mockito.Mockito.*;


@Import(TestContainerConfiguration.class)
@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Spy
    private ModelMapper modelMapper;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    private Employee mockEmployee;
    private EmployeeDto mockEmployeeDto;

    @BeforeEach
    void setup() {
        mockEmployee = Employee.builder()
                .id(1L)
                .name("Siddhesh")
                .email("siddhesh@gmail.com")
                .salary(500000L)
                .build();

        mockEmployeeDto = modelMapper.map(mockEmployee, EmployeeDto.class);

    }

    @Test
    void testGetEmployeeById_WhenEmployeeIdIsPresent_ThenReturnEmployeeDto() {
//        assign
        Long id = 1L;
        Employee mockEmployee = Employee.builder()
                        .id(1L)
                        .name("Siddhesh")
                        .email("siddhesh@gmail.com")
                        .salary(500000L)
                        .build();
        when(employeeRepository.findById(id)).thenReturn(Optional.of(mockEmployee));

//        act
        EmployeeDto employeeDto = employeeService.getEmployeeById(id);

//        assert
        assertThat(employeeDto).isNotNull();
        assertThat(employeeDto.getId()).isEqualTo(id);
        assertThat(employeeDto.getEmail()).isEqualTo(mockEmployee.getEmail());

        verify(employeeRepository).findById(id);
        verify(employeeRepository, atMost(1)).findById(id);
        verify(employeeRepository, times(1)).findById(id);
        verify(employeeRepository, only()).findById(id);
    }

    @Test
    void getEmployeeById_WhenEmployeeIdIsNotPresent_ThenThrowException () {
//        arrange
        when(employeeRepository.findById(anyLong())).thenReturn(Optional.empty());

//        act and assert
        assertThatThrownBy(() -> employeeService.getEmployeeById(1L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Employee not found with id: 1");

        verify(employeeRepository, times(1)).findById(anyLong());

//        assert
    }

    @Test
    void testCreateNewEmployee_WhenValidEmployee_ThenCreateNewEmployee() {

//        assign

        when(employeeRepository.findByEmail(anyString())).thenReturn(List.of());
        when(employeeRepository.save(any(Employee.class))).thenReturn(mockEmployee);

//        act
        EmployeeDto employeeDto = employeeService.createNewEmployee(mockEmployeeDto);

//        assert
        assertThat(employeeDto).isNotNull();
        assertThat(employeeDto.getEmail()).isEqualTo(mockEmployeeDto.getEmail());

        ArgumentCaptor<Employee> employeeArgumentCaptor = ArgumentCaptor.forClass(Employee.class);
        verify(employeeRepository).save(employeeArgumentCaptor.capture());

        Employee capturedEmployee = employeeArgumentCaptor.getValue();
        assertThat(capturedEmployee.getEmail()).isEqualTo(mockEmployee.getEmail());

    }

    @Test
    void testCreateNewEmployee_WhenAttemptingToCreateEmployeeWithExistingEmail_ThenThrowException() {
//        arrange
        when(employeeRepository.findByEmail(mockEmployeeDto.getEmail())).thenReturn(List.of(mockEmployee));

//        act and assert
        assertThatThrownBy(() -> employeeService.createNewEmployee(mockEmployeeDto))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Employee already exists with email: " + mockEmployeeDto.getEmail());

        verify(employeeRepository, times(1)).findByEmail(mockEmployeeDto.getEmail());
        verify(employeeRepository, never()).save(any());
    }

    @Test
    void testUpdateEmployee_WhenEmployeeDoesNotExist_ThenThrowException() {

//        arrange
        when(employeeRepository.findById(mockEmployeeDto.getId())).thenReturn(Optional.empty());

//        act and assert
        assertThatThrownBy(() -> employeeService.updateEmployee(mockEmployeeDto.getId(), mockEmployeeDto))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Employee not found with id: " + mockEmployeeDto.getId());

        verify(employeeRepository, times(1)).findById(mockEmployeeDto.getId());
        verify(employeeRepository, never()).save(any());
    }

    @Test
    void testUpdateEmployee_WhenEmployeeExistButAttemptingToUpdateEmail_ThenThrowException() {

//        arrange
        mockEmployeeDto.setEmail("harshad@gmail.com");
        when(employeeRepository.findById(mockEmployeeDto.getId())).thenReturn(Optional.of(mockEmployee));

//        act and assert
        assertThat(mockEmployee.getEmail()).isNotEqualTo(mockEmployeeDto.getEmail());

        assertThatThrownBy(() -> employeeService.updateEmployee(mockEmployeeDto.getId(), mockEmployeeDto))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("The email of the employee cannot be updated");

        verify(employeeRepository, times(1)).findById(mockEmployeeDto.getId());
        verify(employeeRepository, never()).save(any());

    }

    @Test
    void testUpdateEmployee_WhenEmployeeExist_thenReturnUpdatedEmployee() {
//        arrange
        when(employeeRepository.findById(mockEmployeeDto.getId())).thenReturn(Optional.of(mockEmployee));
        mockEmployee.setName("harshad");
        mockEmployee.setSalary(1000000L);
        when(employeeRepository.save(mockEmployee)).thenReturn(mockEmployee);

//        act
        employeeService.updateEmployee(mockEmployeeDto.getId(), mockEmployeeDto);

//        assert
        assertThat(mockEmployee.getEmail()).isEqualTo(mockEmployeeDto.getEmail());
        verify(employeeRepository, times(1)).findById(mockEmployeeDto.getId());
        verify(employeeRepository, times(1)).save(mockEmployee);
    }

    @Test
    void testDeleteEmployee_WhenEmployeeExist_thenDeleteEmployee() {
//        arrange
        when(employeeRepository.existsById(mockEmployeeDto.getId())).thenReturn(true);
        doNothing().when(employeeRepository).deleteById(1L);

//        act and assert
        assertThatCode(() -> employeeService.deleteEmployee(mockEmployeeDto.getId()))
                .doesNotThrowAnyException();
        verify(employeeRepository, times(1)).deleteById(mockEmployeeDto.getId());
        verify(employeeRepository, times(1)).existsById(mockEmployeeDto.getId());
    }

    @Test
    void testDeleteEmployee_WhenEmployeeDoesNotExist_ThenThrowException() {
//        arrange
        when(employeeRepository.existsById(mockEmployeeDto.getId())).thenReturn(false);

//        act and assert
        assertThatThrownBy(() -> employeeService.deleteEmployee(mockEmployeeDto.getId()))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Employee not found with id: " + mockEmployeeDto.getId());

        verify(employeeRepository, never()).deleteById(mockEmployeeDto.getId());
        verify(employeeRepository, times(1)).existsById(mockEmployeeDto.getId());
    }
}