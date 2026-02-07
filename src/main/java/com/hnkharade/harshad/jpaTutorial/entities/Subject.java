package com.hnkharade.harshad.jpaTutorial.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String title;

    @ToString.Exclude
    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.MERGE, CascadeType.PERSIST}) // owning side
    @JoinColumn(name = "instructor_id")
    private Professor professor;

    @ToString.Exclude
    @ManyToMany(mappedBy = "subjects", cascade = {CascadeType.MERGE, CascadeType.PERSIST}) // inv   erse side
    Set<Student> students = new HashSet<>();
}
