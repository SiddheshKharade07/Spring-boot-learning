package com.hnkharade.harshad.jpaTutorial.repositories;

import com.hnkharade.harshad.jpaTutorial.dto.CBloodGroupStatus;
import com.hnkharade.harshad.jpaTutorial.dto.CPatientInfo;
import com.hnkharade.harshad.jpaTutorial.dto.IPatientInfo;
import com.hnkharade.harshad.jpaTutorial.entities.Patient;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.PatchExchange;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    @Query("select p.id as id, p.name as name, p.email as email from Patient p")
    List<IPatientInfo> getAllPatientsInfo();

    @Query("select new com.hnkharade.harshad.jpaTutorial.dto.CPatientInfo(p.id, p.name) " + " from Patient p")
    List<CPatientInfo> getAllPatientsInfoConcrete();

    @Query("select new com.hnkharade.harshad.jpaTutorial.dto.CBloodGroupStatus(p.bloodGroup, " + " COUNT(p)) from Patient p group by p.bloodGroup order by COUNT(p)")
    List<CBloodGroupStatus> getBloodGroupStatus();

    @Transactional
    @Modifying
    @Query("UPDATE Patient p set p.name = :name where p.id = :id")
    int updatePatientNameWithId(@Param("name") String name, @Param("id") Long id);

    @Transactional
    @Query("SELECT p from Patient p LEFT JOIN FETCH p.appointment")
    List<Patient> getAllPatientWithAppointments();
}
