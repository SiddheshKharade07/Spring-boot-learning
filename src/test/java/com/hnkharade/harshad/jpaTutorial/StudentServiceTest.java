package com.hnkharade.harshad.jpaTutorial;

import com.hnkharade.harshad.jpaTutorial.entities.AdmissionRecord;
import com.hnkharade.harshad.jpaTutorial.entities.Student;
import com.hnkharade.harshad.jpaTutorial.services.ProfessorService;
import com.hnkharade.harshad.jpaTutorial.services.StudentService;
import com.hnkharade.harshad.jpaTutorial.services.SubjectService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class StudentServiceTest {

    @Autowired
    private StudentService studentService;

    @Autowired
    private SubjectService subjectService;

    @Autowired
    private ProfessorService professorService;

    @Test
    void getStudentById() {
        Student student = studentService.getStudentWithSubjectAndProfessor(1L);
        System.out.println(student);
    }

    @Test
    void getAllStudents() {
        List<Student> students = studentService.getAllStudentsWithSubjectAndProfessor();
        students.forEach(student -> System.out.println(student));
    }

    @Test
    void createStudent() {
        Student inputStudent = Student
                .builder()
                .name("Harshad Kharade")
                .build();

        Student student = studentService.createNewStudent(inputStudent);
        System.out.println(student);
    }

    @Test
    void assignSubjecstToStudent() {
        List<Long> subjectIds = subjectService.getAllSubjectIds();
        Student student = studentService.assignSubjects(3L, subjectIds);
        System.out.println(student);
    }

    @Test
    void assignInstructorsToStudent() {
        List<Long> professorIds = professorService.getAllProfessorsIds();
        Student student = studentService.assignProfessors(3L, professorIds);
        System.out.println(student);
    }

    @Test
    void addNewAdmissions() {
        List<Long> studentIds = studentService.getAllStudentsIds();
        studentService.admitStudents(studentIds);
    }

    @Test
    void removeStudentAdmissions() {
        List<Long> studentIds = List.of(1L, 2L);
        studentService.removeAdmissions(studentIds);
    }

    @Test
    void deleteStudent() {
        studentService.deleteStudentSafe(1L);
    }

    @Test
    void deleteAllStudents() {
        List<Long> ids = studentService.getAllStudentsIds();
        studentService.deleteStudentsInBatch(ids);
    }

}
