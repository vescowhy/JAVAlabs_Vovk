package com.vetclinic.controllers.web;

import com.vetclinic.entities.Specialist;
import com.vetclinic.services.SpecialistService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/web/specialists")
@RequiredArgsConstructor
public class SpecialistController {

    private final SpecialistService specialistService;

    @GetMapping("/new")
    public String showAddSpecialistForm(Model model) {
        model.addAttribute("specialist", new Specialist());
        return "specialists/form-specialist";
    }

    @PostMapping("/new")
    public String addSpecialist(@ModelAttribute Specialist specialist) {
        specialistService.createSpecialist(specialist);
        return "redirect:/specialists";
    }

    @GetMapping
    public String listSpecialists(Model model) {
        List<Specialist> specialists = specialistService.getAllSpecialists();
        model.addAttribute("specialists", specialists);
        return "specialists/list-specialists";
    }
}