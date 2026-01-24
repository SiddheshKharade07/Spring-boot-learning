package com.hnkharade.harshad.springbootwebtutorial.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentDTO {

    private Long id;

    @NotBlank(message = "Department should not be empty")
    private String title;

    @AssertTrue(message = "Department should be active and not null")
    @JsonProperty("isActive")
    @NotNull(message = "Department should be active and not null")
    private Boolean isActive;

    @PastOrPresent
    private LocalDate createdAt;

}
