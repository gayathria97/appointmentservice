package com.AppointmentService.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.AppointmentService.dto.AppointmentDto;
import com.AppointmentService.dto.AppointmentPageResponse;
import com.AppointmentService.service.AppointmentService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping("/api/appointments")
@CrossOrigin("*")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @PostMapping
    public ResponseEntity<AppointmentDto> createAppointment(@RequestBody AppointmentDto appointmentDto) {
        AppointmentDto savedAppointment = appointmentService.createAppointment(appointmentDto);
        return new ResponseEntity<>(savedAppointment, HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<AppointmentDto> getAppointmentById(@PathVariable("id") Long id) {
        AppointmentDto appointmentDto = appointmentService.getAppointmentById(id);
        return ResponseEntity.ok(appointmentDto);
    }

    @GetMapping
    public ResponseEntity<AppointmentPageResponse> getAllAppointments(
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "5", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "id", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir
    ) {
        AppointmentPageResponse appointments =
                appointmentService.getAllAppointments(pageNo, pageSize, sortBy, sortDir);
        return ResponseEntity.ok(appointments);
    }

    @PutMapping("{id}")
    public ResponseEntity<AppointmentDto> updatedAppointment(
            @PathVariable("id") Long id,
            @RequestBody AppointmentDto updatedAppointment) {
        AppointmentDto appointmentDto = appointmentService.updateAppointments(id, updatedAppointment);
        return ResponseEntity.ok(appointmentDto);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteAppointment(@PathVariable("id") Long id) {
        appointmentService.deleteAppointment(id);
        return ResponseEntity.ok("Appointment deleted successfully");
    }
}