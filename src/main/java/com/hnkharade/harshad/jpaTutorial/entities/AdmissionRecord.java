package com.hnkharade.harshad.jpaTutorial.entities;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.beans.factory.annotation.Value;

@Entity
@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AdmissionRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer fees;

    @ToString.Exclude
    @OneToOne(fetch = FetchType.LAZY) // owning side
    @JoinColumn(name = "student_id", nullable = false, unique = true)
    private Student student;
}
