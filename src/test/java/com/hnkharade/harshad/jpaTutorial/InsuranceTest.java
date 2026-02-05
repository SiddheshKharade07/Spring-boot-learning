package com.hnkharade.harshad.jpaTutorial;

import com.hnkharade.harshad.jpaTutorial.entities.Insurance;
import com.hnkharade.harshad.jpaTutorial.entities.Patient;
import com.hnkharade.harshad.jpaTutorial.repositories.PatientRepository;
import com.hnkharade.harshad.jpaTutorial.services.InsuranceService;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
public class InsuranceTest {
    @Autowired
    private InsuranceService insuranceService;


    @Test
    public void testAssignInsuranceToPatient() {
        Insurance insurance = Insurance.builder()
                .provider("HDFC Ergo")
                .policyNumber("HDFC_236")
                .validUntil(LocalDate.of(2030, 01, 01))
                .build();

        var assignedInsurance = insuranceService.assignInsuranceToPatient(insurance, 1L);
        System.out.println(assignedInsurance);

        Patient patient = insuranceService.removePatientInsurance(1L);
        System.out.println(patient);
    }
}
