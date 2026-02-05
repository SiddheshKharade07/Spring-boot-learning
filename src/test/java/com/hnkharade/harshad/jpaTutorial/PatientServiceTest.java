package com.hnkharade.harshad.jpaTutorial;

import com.hnkharade.harshad.jpaTutorial.dto.CBloodGroupStatus;
import com.hnkharade.harshad.jpaTutorial.dto.CPatientInfo;
import com.hnkharade.harshad.jpaTutorial.dto.IPatientInfo;
import com.hnkharade.harshad.jpaTutorial.entities.Appointment;
import com.hnkharade.harshad.jpaTutorial.entities.Patient;
import com.hnkharade.harshad.jpaTutorial.repositories.PatientRepository;
import com.hnkharade.harshad.jpaTutorial.services.AppointmentService;
import com.hnkharade.harshad.jpaTutorial.services.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.List;

@SpringBootTest
public class PatientServiceTest {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;
    @Autowired
    private AppointmentService appointmentService;

    @Test
    public void testPatient() {
//        List<Patient> allPatient = patientRepository.findAll();
//        List<CBloodGroupStatus> allPatient = patientRepository.getBloodGroupStatus();
//        allPatient.forEach(patient -> System.out.println(patient));

        int rowsAffected = patientRepository.updatePatientNameWithId("Kabir Singh", Long.valueOf(5));
        System.out.println(rowsAffected);

        patientService.testPatientTransaction();
    }

    @Test
    public void testDeletePatient() {
        patientService.deletePatient(1L);
    }

   @Test
   public void appointmentTest() {
       Appointment appointment = Appointment.builder()
               .appointmentTime(LocalDateTime.of(2026, 9, 29, 12, 0, 0))
               .reason("fever")
               .build();
        var updatedAppointment = appointmentService.createANewAppointment(appointment, 1L, 1L);
       System.out.println(updatedAppointment);
   }

   @Test
    public void fetchall() {
//        List<Patient> allPatients = patientService.findAllPatients();
       List<Patient> allPatients = patientService.getAllPatientsWithAppointments();
        allPatients.forEach(patient -> System.out.println(patient));
   }
}
