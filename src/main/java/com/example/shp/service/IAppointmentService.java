package com.example.shp.service;

import com.example.shp.model.Appointment;
import com.example.shp.model.Doctor;
import com.example.shp.model.Patient;
import com.example.shp.model.StatusAppointment;

import java.time.LocalDate;
import java.util.List;

public interface IAppointmentService {

    List<Appointment> getAllAppointments();

    Appointment getAppointmentById(Long id);

    Appointment saveAppointment(Appointment appointment);

    boolean deleteAppointment(Long id);

    List<Appointment> getAppointmentsByPatient(Patient patient);

    List<Appointment> getAppointmentsByDoctor(Doctor doctor);

    List<Appointment> getAppointmentsByStatus(StatusAppointment status);

    List<Appointment> getAppointmentsByDate(LocalDate appointmentDate);
}
