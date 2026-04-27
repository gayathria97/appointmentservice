package com.AppointmentService.kafkaProducer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.AppointmentService.eventDto.AppointmentCreatedEvent;

@Service
public class AppointmentEventProducer {
	
	private final KafkaTemplate<String, AppointmentCreatedEvent> kafkaTemplate;
	
	public AppointmentEventProducer(KafkaTemplate<String, AppointmentCreatedEvent> kafkaTemplate) {
		this.kafkaTemplate = kafkaTemplate;
	}
	
	public void publishAppointmentCreatedEvent(AppointmentCreatedEvent event) {
		kafkaTemplate.send("DoctorAppointment", event);
	}

}

