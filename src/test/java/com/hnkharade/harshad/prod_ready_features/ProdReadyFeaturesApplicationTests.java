package com.hnkharade.harshad.prod_ready_features;


import com.hnkharade.harshad.prod_ready_features.clients.CurrencyClient;
import com.hnkharade.harshad.prod_ready_features.clients.EmployeeClient;
import com.hnkharade.harshad.prod_ready_features.dto.CurrencyDTO;
import com.hnkharade.harshad.prod_ready_features.dto.EmployeeDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
class ProdReadyFeaturesApplicationTests {

    @Autowired
    private EmployeeClient employeeClient;

    @Autowired
    private CurrencyClient currencyClient;

//	@Test
//	void contextLoads() {
//	}

    @Test
    void getAllEmployees() {
        List<EmployeeDTO> list = employeeClient.getAllEmployees();
        list.forEach(employeeDTO -> System.out.println(employeeDTO));
    }

    @Test
    void getEmployeeById() {
        EmployeeDTO employee = employeeClient.getEmployeeById(3L);
        System.out.println(employee);
    }

    @Test
    void createNewEmployee() {
        EmployeeDTO inputEmployee = EmployeeDTO.builder()
                .name("Dhondba")
                .age(31)
                .email("dhodibapatil712@gmail.com")
                .isActive(true)
                .role("ADMIN")
                .Salary(75000D)
                .dateOfJoining(LocalDate.now())
                .build();
        EmployeeDTO savedEmployeeDTO = employeeClient.createNewEmployee(inputEmployee);
        System.out.println(savedEmployeeDTO);
    }

    @Test
    void deleteEmployeeById() {
        employeeClient.deleteEmployeeById(5503L);
    }

    @Test
    void updateEmployeeById() {
        EmployeeDTO inputEmployee = EmployeeDTO.builder()
                .name("Dhondiram")
                .email("dhondiram@gmail.com")
                .isActive(true)
                .dateOfJoining(LocalDate.of(2023, 2, 15))
                .Salary(78000D)
                .role("ADMIN")
                .age(33)
                .build();
        EmployeeDTO updatedEmployee = employeeClient.updateEmployee(inputEmployee, 5452L);

        System.out.println(updatedEmployee);
    }

    @Test
    void getExchangeRates() {
        String base = "USD";
        List<String> currencies = List.of("INR", "BRL");
        CurrencyDTO currencyDTO = currencyClient.getExchangeRate(base, currencies);
        System.out.println(currencyDTO);
    }

    @Test
    void gerRawData() {
        String base = "USD";
        List<String> currencies = List.of("INR", "BRL");
        CurrencyDTO currencyDTO = currencyClient.rawCall(base, currencies);
        System.out.println(currencyDTO);
    }
}
