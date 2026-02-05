package com.hnkharade.harshad.jpaTutorial.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.action.internal.OrphanRemovalAction;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @OneToOne
    @JoinColumn
    @ToString.Exclude
    private Doctor headDoctor;

    @ManyToMany
    @ToString.Exclude
    private Set<Doctor> doctors = new HashSet<>();
}
