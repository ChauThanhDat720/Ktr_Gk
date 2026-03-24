package com.clinic.controller;

import com.clinic.entity.Doctor;
import com.clinic.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @Autowired
    private DoctorService doctorService;

    @GetMapping({"/", "/home", "/courses"})
    public String home(Model model, 
                       @RequestParam(defaultValue = "1") int page,
                       @RequestParam(required = false) String keyword) {
        int pageSize = 5;
        Page<Doctor> doctorPage = doctorService.getDoctorsPaginatedAndSearch(page, pageSize, keyword);
        model.addAttribute("doctors", doctorPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", doctorPage.getTotalPages());
        model.addAttribute("keyword", keyword);
        return "index";
    }
}
