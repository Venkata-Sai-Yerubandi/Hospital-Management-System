package com.codegnan.hms.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.codegnan.hms.entity.Patient;
import com.codegnan.hms.exception.InvalidPatientIdException;
import com.codegnan.hms.repository.PatientRepository;
@Service
public class PatientService {
	private PatientRepository patientRepository;

	public PatientService(PatientRepository patientRepository) {
		super();
		this.patientRepository = patientRepository;
	}

	public Patient addPatient(Patient patient) {
		return patientRepository.save(patient);
	}
	
	public Patient findPatientById(int id) throws InvalidPatientIdException {
		Optional<Patient> optPatient=patientRepository.findById(id);
		if(optPatient.isEmpty()) {
			throw new InvalidPatientIdException("Patient Id Not Found");
		}
		return optPatient.get();
	}

	public List<Patient> findAllPatients() {
		return patientRepository.findAll();
	}

	public Patient updatePatient(Patient patient) {
		return patientRepository.save(patient);
	}

	public Patient delete(int id) throws InvalidPatientIdException {
		Patient patient=findPatientById(id);
		patientRepository.delete(patient);
		return patient;
		
	}
}
