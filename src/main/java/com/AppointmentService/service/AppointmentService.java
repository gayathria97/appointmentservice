package com.AppointmentService.service;

import java.util.List;

import com.AppointmentService.dto.AppointmentDto;
import com.AppointmentService.dto.AppointmentPageResponse;

public interface AppointmentService {
	
	 AppointmentDto createAppointment(AppointmentDto appointmentDto);

	    AppointmentDto getAppointmentById(Long id);

	    AppointmentPageResponse getAllAppointments(int pageNo, int pageSize, String sortBy, String sortDir);

	    AppointmentDto updateAppointments(Long id, AppointmentDto updatedAppointment);

	    void deleteAppointment(Long id);
	

}
