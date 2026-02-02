package com.hnkharade.harshad.jpaTutorial;

import com.hnkharade.harshad.jpaTutorial.dto.CBloodGroupStatus;
import com.hnkharade.harshad.jpaTutorial.dto.CPatientInfo;
import com.hnkharade.harshad.jpaTutorial.dto.IPatientInfo;
import com.hnkharade.harshad.jpaTutorial.entities.Patient;
import com.hnkharade.harshad.jpaTutorial.repositories.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientServiceTest {

    @Autowired
    private PatientRepository patientRepository;


    @Test
    public void testPatient() {
//        List<Patient> allPatient = patientRepository.findAll();
//        List<CBloodGroupStatus> allPatient = patientRepository.getBloodGroupStatus();
//        allPatient.forEach(patient -> System.out.println(patient));

        int rowsAffected = patientRepository.updatePatientNameWithId("Kabir Singh", Long.valueOf(5));
        System.out.println(rowsAffected);
    }
}
