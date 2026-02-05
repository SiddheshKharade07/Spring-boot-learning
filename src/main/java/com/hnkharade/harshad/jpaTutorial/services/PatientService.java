package com.hnkharade.harshad.jpaTutorial.services;

import com.hnkharade.harshad.jpaTutorial.entities.Patient;
import com.hnkharade.harshad.jpaTutorial.repositories.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    @Transactional
    public void deletePatient(Long patientId) {
        patientRepository.findById(patientId).orElseThrow();
        patientRepository.deleteById(patientId);
    }

    @Transactional
    public void testPatientTransaction() {
        Patient p1 = patientRepository.findById(Long.valueOf(1)).orElseThrow();
        Patient p2 = patientRepository.findById(Long.valueOf(1)).orElseThrow();

        System.out.println(p1 + " " + p2);
        System.out.println(p1 == p2);


//        This changes the name inside DB, It is done by Hibernate
//        without need to write save in the code
        p1.setName("random name");
        System.out.println(p1);
    }

    @Transactional
    public List<Patient> findAllPatients() {
        return patientRepository.findAll();
    }

    public List<Patient> getAllPatientsWithAppointments() {
        return patientRepository.getAllPatientWithAppointments();
    }
}
