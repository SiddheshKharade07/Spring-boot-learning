package com.hnkharade.harshad.jpaTutorial.repositories;

import com.hnkharade.harshad.jpaTutorial.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByIdIn(List<Long> studentIds);

    @Query("SELECT s FROM Student s LEFT JOIN FETCH s.subjects LEFT JOIN FETCH s.professors WHERE s.id = :id")
    Student findByIdWithSubjectsAndProfessors(Long id);

    @Query("SELECT DISTINCT s FROM Student s LEFT JOIN FETCH s.professors LEFT JOIN FETCH s.subjects")
    List<Student> findAllStudentsWithSubjectsAndProfessors();

    @Query("SELECT s.id FROM Student s")
    List<Long> findAllStudentIds();

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query(
            value = "DELETE FROM student_subject WHERE student_id IN (:studentIds)",
            nativeQuery = true
    )
    void deleteStudentSubjects( List<Long> studentIds);

    @Modifying
    @Query(
            value = "DELETE FROM student_professor WHERE student_id IN (:studentIds)",
            nativeQuery = true
    )
    void deleteStudentProfessor( List<Long> studentIds);

    @Modifying
    @Query(
            value = "DELETE FROM admission_record WHERE student_id IN (:studentIds)",
            nativeQuery = true
    )
    void deleteAdmissionRecords(List<Long> studentIds);

}