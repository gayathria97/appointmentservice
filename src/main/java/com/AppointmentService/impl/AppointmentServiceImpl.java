package com.AppointmentService.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.AppointmentService.dto.AppointmentDto;
import com.AppointmentService.dto.AppointmentPageResponse;
import com.AppointmentService.entity.Appointment;
import com.AppointmentService.eventDto.AppointmentCreatedEvent;
import com.AppointmentService.exception.ResourceNotFoundException;
import com.AppointmentService.kafkaProducer.AppointmentEventProducer;
import com.AppointmentService.mapper.AppointmentMapper;
import com.AppointmentService.repository.AppointmentRepository;
import com.AppointmentService.service.AppointmentService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private AppointmentEventProducer producer;

    @Override
    public AppointmentDto createAppointment(AppointmentDto appointmentDto) {
        Appointment appointment = AppointmentMapper.mapToAppointment(appointmentDto);
        Appointment savedAppointment = appointmentRepository.save(appointment);

        AppointmentCreatedEvent event = new AppointmentCreatedEvent(
                savedAppointment.getId(),
                savedAppointment.getDoctorid(),
                savedAppointment.getPatientid(),
                savedAppointment.getAppointmentTime(),
                savedAppointment.getStatus()
        );
        producer.publishAppointmentCreatedEvent(event);

        return AppointmentMapper.mapToAppointmentDto(savedAppointment);
    }

    @Override
    public AppointmentDto getAppointmentById(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No appointment available at this time: " + id));
        return AppointmentMapper.mapToAppointmentDto(appointment);
    }

    @Override
    public AppointmentPageResponse getAllAppointments(int pageNo, int pageSize, String sortBy, String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name())
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

        Page<Appointment> appointmentsPage = appointmentRepository.findAll(pageable);

        List<AppointmentDto> content = appointmentsPage.getContent()
                .stream()
                .map(AppointmentMapper::mapToAppointmentDto)
                .collect(Collectors.toList());

        return new AppointmentPageResponse(
                content,
                appointmentsPage.getNumber(),
                appointmentsPage.getSize(),
                appointmentsPage.getTotalElements(),
                appointmentsPage.getTotalPages(),
                appointmentsPage.isLast()
        );
    }

    @Override
    public AppointmentDto updateAppointments(Long id, AppointmentDto updatedAppointment) {
        Appointment appointment = appointmentRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("No appointment available at this time: " + id)
        );

        appointment.setId(updatedAppointment.getId());
        appointment.setStatus(updatedAppointment.getStatus());
        appointment.setAppointmentTime(updatedAppointment.getAppointmentTime());
        appointment.setCreatedAt(updatedAppointment.getCreatedAt());
        appointment.setUpdatedAt(updatedAppointment.getUpdatedAt());
        appointment.setPatientid(updatedAppointment.getPatientid());
        appointment.setDoctorid(updatedAppointment.getDoctorid());

        Appointment updatedAppointmentObj = appointmentRepository.save(appointment);

        return AppointmentMapper.mapToAppointmentDto(updatedAppointmentObj);
    }

    @Override
    public void deleteAppointment(Long id) {
        Appointment appointment = appointmentRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Appointment not available at this time: " + id)
        );
        appointmentRepository.deleteById(id);
    }
}