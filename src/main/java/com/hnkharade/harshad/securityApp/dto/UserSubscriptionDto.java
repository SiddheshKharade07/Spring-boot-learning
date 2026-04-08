package com.hnkharade.harshad.securityApp.dto;

import com.hnkharade.harshad.securityApp.entities.SubscriptionPlan;
import com.hnkharade.harshad.securityApp.entities.User;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class UserSubscriptionDto {
    private Long id;

    private SubscriptionPlan subscriptionPlan;

    private LocalDate startDate;

    private LocalDate endsDate;

    private Boolean active;
}
