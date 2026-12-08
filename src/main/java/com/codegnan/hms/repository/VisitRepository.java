package com.codegnan.hms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codegnan.hms.entity.Doctor;
import com.codegnan.hms.entity.Patient;
import com.codegnan.hms.entity.Visit;

public interface VisitRepository extends JpaRepository<Visit, Integer> {
	List<Visit> findAllByPatient(Patient patient);
	public List<Visit> findAllByDoctor(Doctor doctor);
}
