package com.hnkharade.harshad.jpaTutorial.services;

import com.hnkharade.harshad.jpaTutorial.entities.Appointment;
import com.hnkharade.harshad.jpaTutorial.entities.Doctor;
import com.hnkharade.harshad.jpaTutorial.entities.Patient;
import com.hnkharade.harshad.jpaTutorial.repositories.AppointmentRepository;
import com.hnkharade.harshad.jpaTutorial.repositories.DoctorRepository;
import com.hnkharade.harshad.jpaTutorial.repositories.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Appointment createANewAppointment(Appointment appointment, Long patientId, Long doctorId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        appointment.setDoctor(doctor);
        appointment.setPatient(patient);

        appointmentRepository.save(appointment);
        return appointment;
    }
}
