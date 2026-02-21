package com.hnkharade.harshad.prod_ready_features.clients;

import com.hnkharade.harshad.prod_ready_features.advice.ApiResponse;
import com.hnkharade.harshad.prod_ready_features.dto.EmployeeDTO;
import com.hnkharade.harshad.prod_ready_features.exceptions.ResourceNotFound;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class EmployeeClientImpl implements EmployeeClient {

    private final RestClient restClient;

    public EmployeeClientImpl(@Qualifier("employeeRestClient") RestClient restClient) {
        this.restClient = restClient;
    }

    Logger log = LoggerFactory.getLogger(EmployeeClientImpl.class);

    @Override
    public List<EmployeeDTO> getAllEmployees() {
        log.trace("trying to retrieve all employees in getAllEmployees");

        try {
            log.info("attempting to call rest client in getAllEmployees");
            ApiResponse<List<EmployeeDTO>> employeeDTOList = restClient.get()
                    .uri("employees")
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
                        log.error(new String(res.getBody().readAllBytes()));
                        throw new ResourceNotFound("Could not create an employee");
                    })
                    .body(new ParameterizedTypeReference<>() {
                    });
            log.debug("successfully retrieved employees in getAllEmployees");
            log.trace("retrieved employees list in getAllEmployees :" + employeeDTOList.getData());
            return employeeDTOList.getData();
        } catch (Exception exception) {
            log.error("Exception occurred in getAllEmployees" + exception);
            throw new RuntimeException(exception);
        }
    }

    @Override
    public EmployeeDTO getEmployeeById(Long employeeId) {
        log.trace("trying to retrieve employee by id in getEmployeeById");

        try {
            log.info("attempting to call rest client in getEmployeeById");
            ApiResponse<EmployeeDTO> employeeResponse = restClient.get()
                    .uri("employees/{employeeId}", employeeId)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
                        log.error(new String(res.getBody().readAllBytes()));
                        throw new ResourceNotFound("Could not create an employee");
                    })
                    .body(new ParameterizedTypeReference<>() {
                    });
            log.debug("successfully retrieved employee by id in getEmployeeById");
            log.trace("retrieved employee in getEmployeeById: " + employeeResponse.getData());
            return employeeResponse.getData();
        } catch (Exception exception) {
            log.error("exception occurred in getEmployeesById " + exception);
            throw new RuntimeException(exception);
        }
    }

    @Override
    public EmployeeDTO createNewEmployee(EmployeeDTO inputEmployee) {
        log.trace("trying to create new employee in createNewEmployee");

        try {
            log.info("attempting to call rest client in createNewEmployee");
            ApiResponse<EmployeeDTO> employeeResponse = restClient.post()
                    .uri("employees")
                    .body(inputEmployee)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
                        log.error(new String(res.getBody().readAllBytes()));
                        throw new ResourceNotFound("Could not create an employee");
                    })
                    .body(new ParameterizedTypeReference<>() {
                    });
            log.debug("successfully created new employee in createNewEmployee");
            log.trace("created employee in createNewEmployee: " + employeeResponse.getData());
            return employeeResponse.getData();
        } catch (Exception exception) {
            log.error("exception occurred in createNewEmployee " + exception);
            throw new RuntimeException(exception);
        }
    }

    @Override
    public void deleteEmployeeById(Long employeeID) {
        log.trace("trying to delete employee by id in deleteEmployeeByIe");

        try {
            log.info("attempting to call rest client in deleteEmployeeById");
            ApiResponse<Boolean> isDeleted = restClient.delete()
                    .uri("employees/{employeeId}", employeeID)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
                        log.error(new String(res.getBody().readAllBytes()));
                        throw new ResourceNotFound("Could not delete an employee with id: " + employeeID);
                    })
                    .body(new ParameterizedTypeReference<>() {
                    });

            if(isDeleted.getData()) log.info("employee deleted successfully in deleteEmployeeById");
        } catch (Exception exception) {
            log.error("exception occurred in deleteEmployeeById " + exception);
            throw new RuntimeException(exception);
        }
    }

    @Override
    public EmployeeDTO updateEmployee(EmployeeDTO inputEmployee, Long employeeId) {
        log.trace("trying to update employee by id in updateEmployee");

        try {
            log.info("attempting to call rest client in updateEmployee");
            ApiResponse<EmployeeDTO> updatedEmployee = restClient.put()
                    .uri("employees/{employeeId}", employeeId)
                    .body(inputEmployee)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
                        log.error(new String(res.getBody().readAllBytes()));
                    })
                    .body(new ParameterizedTypeReference<>() {
                    });
            log.info("employee updated successfully in updateEmployee");
            log.trace("updated employee in updateEmployee: " + updatedEmployee.getData());
            return updatedEmployee.getData();
        } catch (Exception exception) {
            log.error("exception occurred in updateEmployee " + exception);
            throw new RuntimeException(exception);
        }
    }
}
