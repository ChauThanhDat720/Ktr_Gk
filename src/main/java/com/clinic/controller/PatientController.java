package com.clinic.controller;

import com.clinic.entity.Patient;
import com.clinic.entity.Role;
import com.clinic.repository.PatientRepository;
import com.clinic.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Set;

@Controller
public class PatientController {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("patient", new Patient());
        return "register";
    }

    @PostMapping("/register")
    public String registerPatient(@ModelAttribute("patient") Patient patient) {
        // Encode password before saving
        patient.setPassword(passwordEncoder.encode(patient.getPassword()));
        
        // Fetch PATIENT role
        Role patientRole = roleRepository.findByName("PATIENT");
        if (patientRole != null) {
            patient.setRoles(Set.of(patientRole));
        }
        
        // Save to Database
        patientRepository.save(patient);
        
        return "redirect:/login?registered";
    }
}
