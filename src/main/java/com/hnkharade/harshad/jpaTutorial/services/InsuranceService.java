package com.hnkharade.harshad.jpaTutorial.services;

import com.hnkharade.harshad.jpaTutorial.entities.Insurance;
import com.hnkharade.harshad.jpaTutorial.entities.Patient;
import com.hnkharade.harshad.jpaTutorial.repositories.InsuranceRepository;
import com.hnkharade.harshad.jpaTutorial.repositories.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {
    private final InsuranceRepository insuranceRepository;

    private final PatientRepository patientRepository;

    @Transactional
    public Insurance assignInsuranceToPatient(Insurance insurance, Long patientId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(insurance);
        insurance.setPatient(patient);

        return insurance;
    }

    @Transactional
    public Insurance updateInsuranceOfPatient(Insurance insurance, Long patientId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(insurance);
        insurance.setPatient(patient);

        return insurance;
    }

    @Transactional
    public Patient removePatientInsurance(Long patientId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(null);

        return patient;
    }

}
