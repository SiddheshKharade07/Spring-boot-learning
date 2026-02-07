package com.hnkharade.harshad.jpaTutorial;

import com.hnkharade.harshad.jpaTutorial.entities.Professor;
import com.hnkharade.harshad.jpaTutorial.services.ProfessorService;
import com.hnkharade.harshad.jpaTutorial.services.SubjectService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class ProfessorServiceTest {

    @Autowired
    private ProfessorService professorService;

    @Autowired
    private SubjectService subjectService;


    @Test
    void getProfessorById() {
        Professor professor = professorService.getProfessorById(1L);
        System.out.println(professor);
    }

    @Test
    void getAllProfessors() {
        List<Professor> professors = professorService.getAllProfessors();
        professors.forEach(professor -> System.out.println(professor));
    }

    @Test
    void createNewProfessor() {
        Professor inputProfessor = Professor.builder()
                .name("Sameer Patil")
                .build();

        professorService.createProfessor(inputProfessor);
    }

    @Test
    void assignSubjectToProfessor() {
        List<Long> ids = subjectService.getAllSubjectIds();
        Professor professor = professorService.assignSubjectsToProfessor(1L, ids);
        System.out.println(professor);

    }

    @Test
    void removeSubjectAssignedToProfessor() {
        List<Long> professorsIdsIds = professorService.getAllProfessorsIds();
        professorService.removeProfessorFromSubjects(professorsIdsIds);
    }

    @Test
    void deleteProfessorById() {
        professorService.deleteProfessorById(1L);
    }

    @Test
    void DeleteAllProfessors() {
        List<Long> professorIds = professorService.getAllProfessorsIds();
        professorService.deleteAllProfessorsInBatch(professorIds);
    }

}
