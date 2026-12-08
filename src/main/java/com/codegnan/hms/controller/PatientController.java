package com.codegnan.hms.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.hms.entity.Patient;
import com.codegnan.hms.entity.Visit;
import com.codegnan.hms.exception.InvalidPatientIdException;
import com.codegnan.hms.service.PatientService;
import com.codegnan.hms.service.VisitService;

@RestController
@RequestMapping("/patient")
public class PatientController {
	private final PatientService patientService;
	private final VisitService visitService;

	public PatientController(PatientService patientService, VisitService visitService) {
		super();
		this.patientService = patientService;
		this.visitService = visitService;
	}

	@GetMapping("/{id}/visits")
	public ResponseEntity<List<Visit>> getVisitbyDoctor(@PathVariable int id) throws InvalidPatientIdException {
		Patient patient=patientService.findPatientById(id);
		List<Visit> v = visitService.findVisitsByPatient(patient);
		return ResponseEntity.ok(v);
	}

	@PostMapping
	public ResponseEntity<Patient> admit(@RequestBody Patient patient) {
		return ResponseEntity.ok(patientService.addPatient(patient));
	}

	@GetMapping
	public ResponseEntity<List<Patient>> getAllPatients() {

		return ResponseEntity.ok(patientService.findAllPatients());
	}

	@GetMapping("/{id}")
	public ResponseEntity<Patient> find(@PathVariable int id) throws InvalidPatientIdException {
		return ResponseEntity.ok(patientService.findPatientById(id));
	}

	@PutMapping
	public ResponseEntity<Patient> update(@RequestBody Patient patient) {
		return ResponseEntity.ok(patientService.updatePatient(patient));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Patient> delete(@PathVariable int id) throws InvalidPatientIdException {
		return ResponseEntity.ok(patientService.delete(id));
	}
}
