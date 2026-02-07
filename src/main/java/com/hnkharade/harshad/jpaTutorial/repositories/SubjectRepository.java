package com.hnkharade.harshad.jpaTutorial.repositories;

import com.hnkharade.harshad.jpaTutorial.entities.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface SubjectRepository extends JpaRepository<Subject, Long> {

    @Query("SELECT s.id FROM Subject s")
    List<Long> getAllSubjectIds();

    List<Subject> findByIdIn(List<Long> subjectIds);

    @Query("SELECT s from Subject s LEFT JOIN FETCH s.professor WHERE s.id = :id")
    Subject getSubjectById(Long id);

    @Query("SELECT s from Subject s LEFT JOIN FETCH s.professor")
    List<Subject> getAllSubjects();

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("UPDATE Subject s SET s.professor = NULL WHERE s.professor.id IN (:professorId)")
    void clearProfessorFromSubjects(List<Long> professorId);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query(value = "DELETE FROM student_subject ss WHERE ss.subject_id IN (:subjectIds)", nativeQuery = true)
    void clearSubjectFromStudentSubject(List<Long> subjectIds);
}