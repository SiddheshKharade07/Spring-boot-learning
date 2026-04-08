package com.hnkharade.harshad.securityApp.entities;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserSubscription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;

    @ManyToOne
    private SubscriptionPlan subscriptionPlan;

    @CreatedDate
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate endsDate;

    @Column(nullable = false)
    private Boolean active;
}
