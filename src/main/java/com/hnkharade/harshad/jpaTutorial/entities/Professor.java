package com.hnkharade.harshad.jpaTutorial.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@ToString
public class Professor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @ToString.Exclude
    @ManyToMany(mappedBy = "professors") // inverse side
    private Set<Student> students = new HashSet<>();

    @ToString.Exclude
    @OneToMany(mappedBy = "professor", cascade = {CascadeType.MERGE, CascadeType.PERSIST}) // inverse side
    private Set<Subject> subjects = new HashSet<>();
}
