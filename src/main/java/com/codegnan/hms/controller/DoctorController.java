package com.codegnan.hms.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.hms.entity.Doctor;
import com.codegnan.hms.entity.Visit;
import com.codegnan.hms.exception.InvalidDoctorIdException;
import com.codegnan.hms.service.DoctorService;
import com.codegnan.hms.service.VisitService;

@CrossOrigin(origins = "http://127.0.0.1:5500")

@RestController
@RequestMapping("/doctor")
public class DoctorController {
	private final DoctorService doctorService;
	private final VisitService visitService;

	public DoctorController(DoctorService doctorService, VisitService visitService) {
		super();
		this.doctorService = doctorService;
		this.visitService = visitService;
	}

	@GetMapping("/{id}/visits")
	public ResponseEntity<List<Visit>> getVisitbyDoctor(@PathVariable int id) throws InvalidDoctorIdException {
		Doctor doctor = doctorService.findDoctorById(id);
		List<Visit> list = visitService.findVisitByDoctor(doctor);
		return ResponseEntity.ok(list);
	}

	@PostMapping("/hireDoctor")
	public ResponseEntity<Doctor> hireDoctor(@RequestBody Doctor doctor) {
		return ResponseEntity.ok(doctorService.hireDoctor(doctor));
	}

	@GetMapping("/all")
	public ResponseEntity<List<Doctor>> getAllDoctors() {

		return ResponseEntity.ok(doctorService.findAllDoctors());
	}

	@GetMapping("/{id}")
	public ResponseEntity<Doctor> find(@PathVariable int id) throws InvalidDoctorIdException {
		return ResponseEntity.ok(doctorService.findDoctorById(id));
	}

	 @PutMapping("/update/{id}")
	public ResponseEntity<Doctor> update(@RequestBody Doctor doctor) {
		return ResponseEntity.ok(doctorService.updateDoctor(doctor));
	}

	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Doctor> delete(@PathVariable int id) throws InvalidDoctorIdException {
		return ResponseEntity.ok(doctorService.delete(id));
	}
}
