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

import com.codegnan.hms.entity.Visit;
import com.codegnan.hms.exception.InvalidPatientIdException;
import com.codegnan.hms.exception.InvalidVisitIdException;
import com.codegnan.hms.service.DoctorService;
import com.codegnan.hms.service.PatientService;
import com.codegnan.hms.service.VisitService;

@RestController
@RequestMapping("/visit")
public class VisitController {
	private final DoctorService doctorService;
	private final PatientService patientService;
	private final VisitService visitService;

	

	public VisitController(DoctorService doctorService, PatientService patientService, VisitService visitService) {
		super();
		this.doctorService = doctorService;
		this.patientService = patientService;
		this.visitService = visitService;
	}

	@PostMapping
	public ResponseEntity<Visit> admit(@RequestBody Visit visit) {
		return ResponseEntity.ok(visitService.saveVisit(visit));
	}

	@GetMapping
	public ResponseEntity<List<Visit>> getAllVisits() {

		return ResponseEntity.ok(visitService.findAllVisits());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Visit> find(@PathVariable int id) throws InvalidPatientIdException, InvalidVisitIdException {
		return ResponseEntity.ok(visitService.findVisitById(id));
	}

	

	@PutMapping
	public ResponseEntity<Visit> update(@RequestBody Visit visit) throws InvalidVisitIdException {
		return ResponseEntity.ok(visitService.editVisit(visit));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Visit> delete(@PathVariable int id) throws InvalidVisitIdException {
		return ResponseEntity.ok(visitService.deleteVisit(id));
	}

}
