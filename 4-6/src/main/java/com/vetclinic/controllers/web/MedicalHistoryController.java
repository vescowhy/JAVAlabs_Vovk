package com.vetclinic.controllers.web;

import com.vetclinic.entities.MedicalHistory;
import com.vetclinic.entities.Pet;
import com.vetclinic.services.MedicalHistoryService;
import com.vetclinic.services.PetService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/web/medical-histories")
@RequiredArgsConstructor
public class MedicalHistoryController {

    private final MedicalHistoryService medicalHistoryService;
    private final PetService petService;

    @GetMapping("/new")
    public String showAddHistoryForm(Model model) {
        model.addAttribute("history", new MedicalHistory());
        List<Pet> pets = petService.getAllPets();
        model.addAttribute("pets", pets);
        model.addAttribute("today", LocalDate.now());
        return "medical_histories/form-medical-history";
    }

    @PostMapping("/new")
    public String addHistory(@ModelAttribute MedicalHistory history) {
        medicalHistoryService.createHistory(history);
        return "redirect:/medical-histories";
    }

    @GetMapping
    public String listHistories(Model model) {
        List<MedicalHistory> histories = medicalHistoryService.getAllHistories();
        model.addAttribute("histories", histories);
        return "medical_histories/list-medical-histories";
    }
}