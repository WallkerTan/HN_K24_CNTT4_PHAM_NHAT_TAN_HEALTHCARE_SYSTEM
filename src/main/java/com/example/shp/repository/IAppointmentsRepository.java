package com.example.shp.repository;

import com.example.shp.model.Appointment;
import com.example.shp.model.Doctor;
import com.example.shp.model.Patient;
import com.example.shp.model.StatusAppointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface IAppointmentsRepository extends JpaRepository<Appointment, Integer> {

    Appointment getAppointmentById(Long id);
    boolean deleteAppointmentById(Long id);
    List<Appointment> findByPatient(Patient patient);

    List<Appointment> findByDoctor(Doctor doctor);

    List<Appointment> findByStatus(StatusAppointment status);

    List<Appointment> findByAppointmentDate(LocalDate appointmentDate);

}
