package com.AppointmentService.mapper;

import com.AppointmentService.dto.AppointmentDto;
import com.AppointmentService.entity.Appointment;

public class AppointmentMapper {
	
	public static AppointmentDto mapToAppointmentDto(Appointment appointment) {
		return new AppointmentDto(
				appointment.getId(),
				appointment.getStatus(),
				appointment.getAppointmentTime(),
				appointment.getCreatedAt(),
				appointment.getUpdatedAt(),
				appointment.getPatientid(),
				appointment.getDoctorid()
				);
	}
	
	public static Appointment mapToAppointment(AppointmentDto appointmentDto) {
		return new Appointment(
				appointmentDto.getId(),
				appointmentDto.getStatus(),
				appointmentDto.getAppointmentTime(),
				appointmentDto.getCreatedAt(),
				appointmentDto.getUpdatedAt(),
				appointmentDto.getPatientid(),
				appointmentDto.getDoctorid()
				);
	}
	
	
}
