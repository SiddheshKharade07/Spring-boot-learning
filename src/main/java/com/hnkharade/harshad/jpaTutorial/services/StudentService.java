package com.hnkharade.harshad.jpaTutorial.services;

import com.hnkharade.harshad.jpaTutorial.entities.AdmissionRecord;
import com.hnkharade.harshad.jpaTutorial.entities.Professor;
import com.hnkharade.harshad.jpaTutorial.entities.Student;
import com.hnkharade.harshad.jpaTutorial.entities.Subject;
import com.hnkharade.harshad.jpaTutorial.repositories.AdmissionRecordRepository;
import com.hnkharade.harshad.jpaTutorial.repositories.ProfessorRepository;
import com.hnkharade.harshad.jpaTutorial.repositories.StudentRepository;
import com.hnkharade.harshad.jpaTutorial.repositories.SubjectRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final ProfessorRepository professorRepository;
    private final SubjectRepository subjectRepository;
    private final AdmissionRecordRepository admissionRecordRepository;


    @Transactional
    public List<Long> getAllStudentsIds() {
        return studentRepository.findAllStudentIds();
    }

    @Transactional
    public Student getStudentWithSubjectAndProfessor(Long id) {
        return studentRepository.findByIdWithSubjectsAndProfessors(id);
    }

    @Transactional
    public List<Student> getAllStudentsWithSubjectAndProfessor() {
        return studentRepository.findAllStudentsWithSubjectsAndProfessors();
    }

    @Transactional
    public Student createNewStudent(Student inputStudent) {
        Student student = studentRepository.save(inputStudent);
        return student;
    }

    @Transactional
    public Student assignProfessors(Long studentId, List<Long> professorIds) {
            Student student = studentRepository.findByIdWithSubjectsAndProfessors(studentId);
            List<Professor> professors = professorRepository.findByIdIn(professorIds);

            professors.forEach(professor -> {
                professor.getStudents().add(student);
                student.getProfessors().add(professor);
            });

            return student;
    }

    @Transactional
    public Student assignSubjects(Long studentId, List<Long> subjectIds) {
        Student student = studentRepository.findByIdWithSubjectsAndProfessors(studentId);
        List<Subject> subjects = subjectRepository.findByIdIn(subjectIds);

        subjects.forEach(subject -> {
            subject.getStudents().add(student);
            student.getSubjects().add(subject);
        });

        return student;
    }

    @Transactional
    public List<Student> admitStudents(List<Long> studentIds) {
        List<Student> students = studentRepository.findByIdIn(studentIds);

        students.forEach(student -> {
            if(student.getAdmission() == null) {
                AdmissionRecord newAdmission = AdmissionRecord.builder().student(student).fees(100000).build();
                admissionRecordRepository.save(newAdmission);
            }
        });

        return students;
    }

    @Transactional
    public List<Student> removeAdmissions(List<Long> studentIds) {
        List<Student> students = studentRepository.findByIdIn(studentIds);
        students.forEach(student -> student.setAdmission(null));

        return students;
    }

    @Transactional
    public void deleteStudentSafe(Long id) {
        Student student = studentRepository.findByIdWithSubjectsAndProfessors(id);

        // remove associations from join tables
        student.getSubjects().forEach(subject -> subject.getStudents().remove(student));
        student.getSubjects().clear();

        student.getProfessors().forEach(prof -> prof.getStudents().remove(student));
        student.getProfessors().clear();

        // finally delete the student
        studentRepository.delete(student);
    }


    @Transactional
    public void deleteStudentsInBatch(List<Long> studentIds) {
        int batchSize = 500;

        for (int i = 0; i < studentIds.size(); i += batchSize) {
            List<Long> batch = studentIds.subList(
                    i,
                    Math.min(i + batchSize, studentIds.size())
            );
            studentRepository.deleteStudentSubjects(batch);
            studentRepository.deleteStudentProfessor(batch);
            studentRepository.deleteAdmissionRecords(batch);

            studentRepository.deleteAllByIdInBatch(studentIds);

        }
    }
}
