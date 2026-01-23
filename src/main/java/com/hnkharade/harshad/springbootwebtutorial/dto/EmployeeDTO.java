package com.hnkharade.harshad.springbootwebtutorial.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.hnkharade.harshad.springbootwebtutorial.annotations.EmployeeRoleValidation;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {
    private Long id;

    @NotBlank(message = "Required field in employee: name")
    @Size(min = 2, max = 12, message = "Numbers of characters in the name must be in rage : [2, 12]")
    private String name;

    @Email(message = "Email should be valid")
    private String email;

    @Max(value = 80, message = "Age cannot be greater than 80")
    @Min(value = 18, message = "Age of employee cannot be less than 18")
    private Integer age;

    @Positive(message = "Salary should be positive value")
    @Digits(integer = 6, fraction = 2, message = "Salary should be in the form of xxxxxx.xx")
    private Double Salary;

//    @Pattern(regexp = "^(USER|ADMIN)$", message = "Role can either be USER or ADMIN")
    @EmployeeRoleValidation
    @NotBlank(message = "Role of employee should not blank")
    private String role;

    @PastOrPresent(message = "Date should be valid")
    private LocalDate dateOfJoining;

    public Boolean getActive() {
        return isActive;
    }

    @AssertTrue(message = "Employee should be active")
    @JsonProperty("isActive")
    private Boolean isActive;
}
