package com.codegnan.hms.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.codegnan.hms.entity.Doctor;
import com.codegnan.hms.exception.InvalidDoctorIdException;
import com.codegnan.hms.repository.DoctorRepository;
@Service
public class DoctorService {
	private DoctorRepository doctorRepository;

	public DoctorService(DoctorRepository doctorRepository) {
		super();
		this.doctorRepository = doctorRepository;
	}

	public Doctor hireDoctor(Doctor doctor) {
		return doctorRepository.save(doctor);
	}

	public Doctor findDoctorById(int id) throws InvalidDoctorIdException {
		Optional<Doctor> optDoctor = doctorRepository.findById(id);
		if (optDoctor.isEmpty()) {
			throw new InvalidDoctorIdException("Doctor id not found");
		}

		return optDoctor.get();
	}

	public List<Doctor> findAllDoctors() {
		return doctorRepository.findAll();
	}

	public Doctor updateDoctor(Doctor doctor) {
		return doctorRepository.save(doctor);
	}

	public Doctor delete(int id) throws InvalidDoctorIdException {
	
		Doctor doctor = findDoctorById(id);
		doctorRepository.delete(doctor);
		return doctor;
	}

}
