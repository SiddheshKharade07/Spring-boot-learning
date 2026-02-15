package com.hnkharade.harshad.prod_ready_features.clients;

import com.hnkharade.harshad.prod_ready_features.advice.ApiResponse;
import com.hnkharade.harshad.prod_ready_features.dto.EmployeeDTO;
import com.hnkharade.harshad.prod_ready_features.exceptions.ResourceNotFound;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@RequiredArgsConstructor
@Service
public class EmployeeClientImpl implements EmployeeClient {

    private final RestClient restClient;

    @Override
    public List<EmployeeDTO> getAllEmployees() {
        try {
            ApiResponse<List<EmployeeDTO>> employeeDTOList = restClient.get()
                    .uri("employees")
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });

            return employeeDTOList.getData();
        } catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    @Override
    public EmployeeDTO getEmployeeById(Long employeeId) {
        try {
            ApiResponse<EmployeeDTO> employeeResponse = restClient.get()
                    .uri("employees/{employeeId}", employeeId)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });

            return employeeResponse.getData();
        } catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    @Override
    public EmployeeDTO createNewEmployee(EmployeeDTO inputEmployee) {
        try {
            ApiResponse<EmployeeDTO> employeeResponse = restClient.post()
                    .uri("employees")
                    .body(inputEmployee)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
                        System.out.println("Error occurred: " + new String(res.getBody().readAllBytes()));
                        throw new ResourceNotFound("Could not create an employee");
                    })
                    .body(new ParameterizedTypeReference<>() {
                    });

            return employeeResponse.getData();
        } catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    @Override
    public void deleteEmployeeById(Long employeeID) {
        try {
            ApiResponse<Boolean> isDeleted = restClient.delete()
                    .uri("employees/{employeeId}", employeeID)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
                        System.out.println("error occurred: " + new String(res.getBody().readAllBytes()));
                        throw new ResourceNotFound("Could not delete an employee with id: " + employeeID);
                    })
                    .body(new ParameterizedTypeReference<>() {
                    });

            if(isDeleted.getData()) System.out.println("Employee deleted successfully");
        } catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    @Override
    public EmployeeDTO updateEmployee(EmployeeDTO inputEmployee, Long employeeId) {
        try {
            ApiResponse<EmployeeDTO> updatedEmployee = restClient.put()
                    .uri("employees/{employeeId}", employeeId)
                    .body(inputEmployee)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
                        System.out.println("error occurred: " + new String(res.getBody().readAllBytes()));
                    })
                    .body(new ParameterizedTypeReference<>() {
                    });

            return updatedEmployee.getData();
        } catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }
}
