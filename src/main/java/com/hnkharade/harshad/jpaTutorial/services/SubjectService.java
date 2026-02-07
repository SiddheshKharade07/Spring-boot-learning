package com.hnkharade.harshad.jpaTutorial.services;

import com.hnkharade.harshad.jpaTutorial.entities.Professor;
import com.hnkharade.harshad.jpaTutorial.entities.Subject;
import com.hnkharade.harshad.jpaTutorial.repositories.ProfessorRepository;
import com.hnkharade.harshad.jpaTutorial.repositories.SubjectRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SubjectService {

    private final SubjectRepository subjectRepository;
    private final ProfessorRepository professorRepository;

    @Transactional
    public Subject getSubjectById(Long id) {
        return subjectRepository.getSubjectById(id);
    }

    @Transactional
    public List<Long> getAllSubjectIds() {
        return subjectRepository.getAllSubjectIds();
    }

    @Transactional
    public List<Subject> getAllSubjects() {
        return subjectRepository.getAllSubjects();
    }

    @Transactional
    public Subject createSubject(Subject inputSubject) {
        return subjectRepository.save(inputSubject);
    }

    @Transactional
    public Subject assignProfessor(Long professorId, Long subjectId) {
        Professor professor = professorRepository.getProfessorById(professorId);
        Subject subject = subjectRepository.findById(subjectId).orElseThrow();
        professor.getSubjects().add(subject);
        subject.setProfessor(professor);
        return subject;
    }

    @Transactional
    public void deleteSubject(Long id) {
        Subject subject = subjectRepository.getSubjectById(id);
        subject.getStudents().forEach(student -> student.getSubjects().remove(subject));
        subjectRepository.deleteById(id);
    }

    @Transactional
    public void deleteSubjects(List<Long> subjectIds) {
        int batchSize = 500;

        for(int i = 0; i < subjectIds.size(); i += batchSize) {
            List<Long> batch = subjectIds.subList(
                    i, Math.min(i+batchSize, subjectIds.size())
            );

            subjectRepository.clearSubjectFromStudentSubject(batch);
            subjectRepository.deleteAllByIdInBatch(batch);
        }
    }
}
