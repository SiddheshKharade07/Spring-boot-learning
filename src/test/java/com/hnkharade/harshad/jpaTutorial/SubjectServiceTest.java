package com.hnkharade.harshad.jpaTutorial;

import com.hnkharade.harshad.jpaTutorial.entities.Professor;
import com.hnkharade.harshad.jpaTutorial.entities.Subject;
import com.hnkharade.harshad.jpaTutorial.services.ProfessorService;
import com.hnkharade.harshad.jpaTutorial.services.SubjectService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class SubjectServiceTest {

    @Autowired
    private SubjectService subjectService;

    @Autowired
    private ProfessorService professorService;

    @Test
    void getSubjet() {
        Subject subject = subjectService.getSubjectById(1L);
        System.out.println(subject);
        System.out.println(subject.getProfessor());
    }

    @Test
    void getAllSubjects() {
        List<Subject> allSubjects = subjectService.getAllSubjects();
        allSubjects.forEach(subject -> {
            System.out.println(subject);
            System.out.println(subject.getProfessor());
        });
    }

    @Test
    void createSubject() {
        Professor professor = professorService.getProfessorById(2L);
        Subject inputSubject = Subject.builder()
                .title("Object Oriented Programming")
                .professor(professor)
                .build();

        Subject subject = subjectService.createSubject(inputSubject);
        System.out.println(subject);
        System.out.println(professor.getSubjects());
    }

    @Test
    void setProfessor() {
        Subject subject = subjectService.assignProfessor(3L, 1L);
        System.out.println(subject);
        System.out.println(subject.getProfessor());
    }

    @Test
    void deleteSubjectById() {
        subjectService.deleteSubject(1L);
    }

    @Test
    void deleteAllSubject() {
        List<Long> subjectIds = subjectService.getAllSubjectIds();
        subjectService.deleteSubjects(subjectIds);
    }
}