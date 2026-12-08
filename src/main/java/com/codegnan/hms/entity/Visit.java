package com.codegnan.hms.entity;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity

public class Visit {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	int id;
	
	@ManyToOne
	@JoinColumn(name="p_id")
	Patient patient;
	
	@ManyToOne
	@JoinColumn(name="d_id")
	Doctor doctor;
	
	
	Date date;
	String disease;
	double weight;
	double temperature;
	double bp;
	String modeOfPayment;
	
	public Visit() {
		
	}

	public Visit(int id, Date date, String disease, double weight, double temperature,
			double bp, String modeOfPayment) {
		super();
		this.id = id;
		
		this.date = date;
		this.disease = disease;
		this.weight = weight;
		this.temperature = temperature;
		this.bp = bp;
		this.modeOfPayment = modeOfPayment;
	}
	
	public Visit(  Date date, String disease, double weight, double temperature,
			double bp, String modeOfPayment) {
		super();
		
		
		this.date = date;
		this.disease = disease;
		this.weight = weight;
		this.temperature = temperature;
		this.bp = bp;
		this.modeOfPayment = modeOfPayment;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Patient getPatient() {
		return patient;
	}

	public void setPatient(Patient patient) {
		this.patient = patient;
	}

	public Doctor getDoctor() {
		return doctor;
	}

	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getDisease() {
		return disease;
	}

	public void setDisease(String disease) {
		this.disease = disease;
	}

	public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	public double getTemperature() {
		return temperature;
	}

	public void setTemperature(double temperature) {
		this.temperature = temperature;
	}

	public double getBp() {
		return bp;
	}

	public void setBp(double bp) {
		this.bp = bp;
	}

	public String getModeOfPayment() {
		return modeOfPayment;
	}

	public void setModeOfPayment(String modeOfPayment) {
		this.modeOfPayment = modeOfPayment;
	}
	
	
	
}
