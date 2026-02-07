package com.hnkharade.harshad.jpaTutorial.repositories;

import com.hnkharade.harshad.jpaTutorial.entities.AdmissionRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdmissionRecordRepository extends JpaRepository<AdmissionRecord, Long> {
}