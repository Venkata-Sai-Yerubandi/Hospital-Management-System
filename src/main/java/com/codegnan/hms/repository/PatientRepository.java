package com.codegnan.hms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codegnan.hms.entity.Patient;

public interface PatientRepository  extends JpaRepository<Patient, Integer> {

}
