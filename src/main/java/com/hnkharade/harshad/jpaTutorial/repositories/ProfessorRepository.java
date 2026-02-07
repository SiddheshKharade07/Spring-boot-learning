package com.hnkharade.harshad.jpaTutorial.repositories;

import com.hnkharade.harshad.jpaTutorial.entities.Professor;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProfessorRepository extends JpaRepository<Professor, Long> {

    List<Professor> findByIdIn(List<Long> professorIds);

    @Query("SELECT p FROM Professor p LEFT JOIN FETCH p.students LEFT JOIN FETCH p.subjects WHERE p.id = :id")
    Professor getProfessorById(Long id);

    @Query("SELECT DISTINCT p FROM Professor p LEFT JOIN FETCH p.students LEFT JOIN FETCH p.subjects")
    List<Professor> getAllProfessors();

    @Query("SELECT p.id FROM Professor p")
    List<Long> getAllProfessorIds();

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query(value = "DELETE FROM student_professor WHERE professor_id IN (:professorIds)", nativeQuery = true)
    void deleteProfessorStudent(List<Long> professorIds);

}