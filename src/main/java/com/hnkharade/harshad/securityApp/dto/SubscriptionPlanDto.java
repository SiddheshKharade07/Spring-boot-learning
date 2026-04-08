package com.hnkharade.harshad.securityApp.dto;

import com.hnkharade.harshad.securityApp.entities.enums.Subscription;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SubscriptionPlanDto {
    private Long id;

    private String name;

    private Double price;

    private Integer durationInDays;

    private Boolean active;
}
