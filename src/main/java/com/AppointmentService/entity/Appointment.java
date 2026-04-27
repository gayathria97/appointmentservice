package com.AppointmentService.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table( name = "appointments")
public class Appointment {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	

	
	private String status;
	
	private LocalDateTime appointmentTime;
	
	private LocalDateTime createdAt;
	
	private LocalDateTime updatedAt;
	
	private Long patientid;
	
	private Long doctorid;
	

	public Appointment(Long id, String status, LocalDateTime appointmentTime,
			LocalDateTime createdAt, LocalDateTime updatedAt, Long patientid, Long doctorid) {
		super();
		this.id = id;
		this.status = status;
		this.appointmentTime = appointmentTime;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
		this.patientid = patientid;
		this.doctorid = doctorid;
	}


	public Appointment() {
		super();
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}

	
	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	public LocalDateTime getAppointmentTime() {
		return appointmentTime;
	}


	public void setAppointmentTime(LocalDateTime appointmentTime) {
		this.appointmentTime = appointmentTime;
	}


	public LocalDateTime getCreatedAt() {
		return createdAt;
	}


	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}


	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}


	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}


	public Long getPatientid() {
		return patientid;
	}


	public void setPatientid(Long patientid) {
		this.patientid = patientid;
	}


	public Long getDoctorid() {
		return doctorid;
	}


	public void setDoctorid(Long doctorid) {
		this.doctorid = doctorid;
	}

}
