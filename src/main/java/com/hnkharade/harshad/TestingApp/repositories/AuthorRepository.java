package com.hnkharade.harshad.TestingApp.repositories;

import com.hnkharade.harshad.TestingApp.entities.Author;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AuthorRepository extends JpaRepository<Author, Long> {
    Optional<Author> findByName(String name);

    Boolean existsByEmail(@NotBlank String email);
}
