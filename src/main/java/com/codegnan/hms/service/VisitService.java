package com.codegnan.hms.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.codegnan.hms.entity.Doctor;
import com.codegnan.hms.entity.Patient;
import com.codegnan.hms.entity.Visit;
import com.codegnan.hms.exception.InvalidVisitIdException;
import com.codegnan.hms.repository.VisitRepository;
@Service
public class VisitService {
	private VisitRepository visitRepository;

	public VisitService(VisitRepository visitRepository) {
		super();
		this.visitRepository = visitRepository;
	}
	
	public Visit saveVisit(Visit visit) {
		return visitRepository.save(visit);
	}
	
	public List<Visit> findAllVisits() {
		return visitRepository.findAll();
	}
	
	public List<Visit> findVisitsByPatient(Patient patient){
		return visitRepository.findAllByPatient(patient);
	}
	
	public List<Visit> findVisitByDoctor(Doctor doctor){
		return visitRepository.findAllByDoctor(doctor);
	}
	
	public Visit findVisitById(int id) throws InvalidVisitIdException {
		Optional<Visit> optVisit=visitRepository.findById(id);
		if(optVisit.isEmpty()) {
			throw new InvalidVisitIdException("Visit Id :" +id);
			
		}
		return optVisit.get();
	}
	
	public Visit editVisit(Visit visit) throws InvalidVisitIdException{
		findVisitById(visit.getId());
		return visitRepository.save(visit);
	}
	
	public  Visit deleteVisit(int id) throws InvalidVisitIdException{
		Visit visit=findVisitById(id);
		visitRepository.deleteById(id);
		return visit;
	}
	
}
