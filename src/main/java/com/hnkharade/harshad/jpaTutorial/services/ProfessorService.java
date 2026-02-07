package com.hnkharade.harshad.jpaTutorial.services;

import com.hnkharade.harshad.jpaTutorial.entities.Professor;
import com.hnkharade.harshad.jpaTutorial.entities.Subject;
import com.hnkharade.harshad.jpaTutorial.repositories.ProfessorRepository;
import com.hnkharade.harshad.jpaTutorial.repositories.StudentRepository;
import com.hnkharade.harshad.jpaTutorial.repositories.SubjectRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProfessorService {

    private final ProfessorRepository professorRepository;
    private final SubjectRepository subjectRepository;
    private final StudentRepository studentRepository;

    @Transactional
    public Professor getProfessorById(Long id) {
        return professorRepository.getProfessorById(id);
    }

    @Transactional
    public List<Professor> getAllProfessors() {
        return professorRepository.getAllProfessors();
    }

    @Transactional
    public List<Long> getAllProfessorsIds() {
        return professorRepository.getAllProfessorIds();
    }

    @Transactional
    public Professor createProfessor(Professor inputProfessor) {
        return professorRepository.save(inputProfessor);
    }

    @Transactional
    public Professor assignSubjectsToProfessor(Long professorId, List<Long> subjectIds) {
        Professor professor = professorRepository.getProfessorById(professorId);
        List<Subject> subjects = subjectRepository.findByIdIn(subjectIds);

        subjects.forEach(subject -> {
            subject.setProfessor(professor);
            professor.getSubjects().add(subject);
        });

        return professor;
    }

    @Transactional
    public void removeProfessorFromSubjects(List<Long> professorId) {
        subjectRepository.clearProfessorFromSubjects(professorId);
    }

    @Transactional
    public void deleteProfessorById(Long id) {
        Professor professor = professorRepository.getProfessorById(id);
        professor.getStudents().forEach(student -> student.getProfessors().remove(professor));
        professor.getSubjects().forEach(subject -> subject.setProfessor(null));
        professor.getSubjects().clear();
        professor.getStudents().clear();

        professorRepository.deleteById(id);
    }

    @Transactional
    public void deleteAllProfessorsInBatch(List<Long> professorIds) {
        int batchSize = 500;

        for(int i = 0; i < professorIds.size(); i += batchSize) {
            List<Long> batch = professorIds.subList(
                    i, Math.min(i + batchSize, professorIds.size())
            );
            professorRepository.deleteProfessorStudent(batch);
            subjectRepository.clearProfessorFromSubjects(batch);

            professorRepository.deleteAllByIdInBatch(batch);
        }
    }
}
