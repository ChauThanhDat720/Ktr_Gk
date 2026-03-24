package com.clinic.config;

import com.clinic.entity.Department;
import com.clinic.entity.Doctor;
import com.clinic.entity.Patient;
import com.clinic.entity.Role;
import com.clinic.repository.DepartmentRepository;
import com.clinic.repository.DoctorRepository;
import com.clinic.repository.PatientRepository;
import com.clinic.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Arrays;
import java.util.Set;

@Configuration
public class DataSeeder {

    @Bean
    public CommandLineRunner initData(DepartmentRepository departmentRepository, 
                                      DoctorRepository doctorRepository,
                                      RoleRepository roleRepository,
                                      PatientRepository patientRepository,
                                      PasswordEncoder passwordEncoder) {
        return args -> {
            if (roleRepository.count() == 0) {
                Role adminRole = new Role(null, "ADMIN");
                Role patientRole = new Role(null, "PATIENT");
                roleRepository.saveAll(Arrays.asList(adminRole, patientRole));

                Patient admin = new Patient();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setEmail("admin@clinic.com");
                admin.setRoles(Set.of(adminRole));
                patientRepository.save(admin);

                Patient user = new Patient();
                user.setUsername("user");
                user.setPassword(passwordEncoder.encode("user123"));
                user.setEmail("user@clinic.com");
                user.setRoles(Set.of(patientRole));
                patientRepository.save(user);
            }

            if (departmentRepository.count() == 0) {
                Department dept1 = new Department(null, "Cardiology");
                Department dept2 = new Department(null, "Neurology");
                Department dept3 = new Department(null, "Orthopedics");
                departmentRepository.saveAll(Arrays.asList(dept1, dept2, dept3));

                String[] doctorImages = {
                    "https://img.freepik.com/free-photo/smiling-asian-male-doctor-pointing-upwards_1262-18321.jpg",
                    "https://img.freepik.com/free-photo/pleased-young-female-doctor-wearing-medical-robe-stethoscope-around-neck-standing-with-closed-posture_409827-254.jpg",
                    "https://img.freepik.com/free-photo/doctor-with-his-arms-crossed-white-background_1368-5790.jpg",
                    "https://img.freepik.com/free-photo/portrait-successful-mid-adult-doctor-with-crossed-arms_1262-12865.jpg",
                    "https://img.freepik.com/free-photo/beautiful-young-female-doctor-looking-camera-office_1301-7807.jpg",
                    "https://img.freepik.com/free-photo/handsome-young-male-doctor-with-stethoscope-standing-against-blue-background_662251-343.jpg"
                };

                for (int i = 1; i <= 12; i++) {
                    Doctor doctor = new Doctor();
                    doctor.setName("Bác sĩ " + i);
                    doctor.setSpecialty("Chuyên khoa " + i);
                    doctor.setImage(doctorImages[i % doctorImages.length]);
                    doctor.setDepartment(i % 3 == 0 ? dept1 : (i % 2 == 0 ? dept2 : dept3));
                    doctorRepository.save(doctor);
                }
            }
        };
    }
}
