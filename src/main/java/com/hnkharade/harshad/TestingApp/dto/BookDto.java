package com.hnkharade.harshad.TestingApp.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BookDto {
    private Long id;

    @NotBlank
    private String title;

    @Positive
    private Double price;

    @NotNull
    private Long isbn;

    @NotNull
    @PastOrPresent
    private LocalDate publishedDate;

    @NotEmpty
    private Set<Long> authorIds;
}
