package com.clinic.controller;

import com.clinic.entity.Appointment;
import com.clinic.entity.Doctor;
import com.clinic.entity.Patient;
import com.clinic.repository.AppointmentRepository;
import com.clinic.repository.PatientRepository;
import com.clinic.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/enroll")
public class AppointmentController {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private PatientRepository patientRepository;

    @GetMapping("/doctor/{id}")
    public String showEnrollForm(@PathVariable Long id, Model model) {
        Doctor doctor = doctorService.getDoctorById(id);
        if (doctor == null) {
            return "redirect:/home";
        }
        model.addAttribute("doctor", doctor);
        return "enroll-form";
    }

    @PostMapping("/doctor/{id}")
    public String bookAppointment(@PathVariable Long id, 
                                  @RequestParam("appointmentDate") 
                                  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime appointmentDate,
                                  Authentication authentication) {
        Doctor doctor = doctorService.getDoctorById(id);
        Patient patient = patientRepository.findByUsername(authentication.getName()).orElse(null);
        
        if (doctor != null && patient != null) {
            Appointment appt = new Appointment();
            appt.setDoctor(doctor);
            appt.setPatient(patient);
            appt.setAppointmentDate(appointmentDate);
            appointmentRepository.save(appt);
        }
        return "redirect:/home?enrolled";
    }

    @GetMapping("/my-appointments")
    public String myAppointments(Model model, Authentication authentication) {
        String username = authentication.getName();
        java.util.List<Appointment> appointments = appointmentRepository.findByPatient_UsernameOrderByAppointmentDateDesc(username);
        model.addAttribute("appointments", appointments);
        return "my-appointments";
    }
}
