package com.example.shp.service.impl;

import com.example.shp.model.Appointment;
import com.example.shp.model.Doctor;
import com.example.shp.model.Patient;
import com.example.shp.model.StatusAppointment;
import com.example.shp.repository.IAppointmentsRepository;
import com.example.shp.service.IAppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentImpl implements IAppointmentService {
    private final IAppointmentsRepository appointmentsRepository;
    @Override
    public List<Appointment> getAllAppointments() {
        return appointmentsRepository.findAll();
    }

    @Override
    public Appointment getAppointmentById(Long id) {
        return appointmentsRepository.getAppointmentById(id);
    }

    @Override
    public Appointment saveAppointment(Appointment appointment) {
        return appointmentsRepository.save(appointment);
    }

    @Override
    public boolean deleteAppointment(Long id) {
        return appointmentsRepository.deleteAppointmentById(id);
    }

    @Override
    public List<Appointment> getAppointmentsByPatient(Patient patient) {
        return appointmentsRepository.findByPatient(patient);
    }

    @Override
    public List<Appointment> getAppointmentsByDoctor(Doctor doctor) {
        return appointmentsRepository.findByDoctor(doctor);
    }

    @Override
    public List<Appointment> getAppointmentsByStatus(StatusAppointment status) {
        return appointmentsRepository.findByStatus(status);
    }

    @Override
    public List<Appointment> getAppointmentsByDate(LocalDate appointmentDate) {
        return appointmentsRepository.findByAppointmentDate(appointmentDate);
    }

}
