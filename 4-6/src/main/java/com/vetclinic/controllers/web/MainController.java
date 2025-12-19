package com.vetclinic.controllers.web;

import com.vetclinic.services.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class MainController {

    private final PetService petService;
    private final OwnerService ownerService;
    private final MedicalHistoryService medicalHistoryService;
    private final SpecialistService specialistService;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/pets")
    public String petsPage(Model model) {
        model.addAttribute("pets", petService.getAllPets());
        return "pets/list-pets";
    }

    @GetMapping("/owners")
    public String ownersPage(Model model) {
        model.addAttribute("owners", ownerService.getAllOwners());
        return "owners/list-owners";
    }

    @GetMapping("/medical-histories")
    public String historiesPage(Model model) {
        model.addAttribute("histories", medicalHistoryService.getAllHistories());
        return "medical_histories/list-medical-histories";
    }

    @GetMapping("/specialists")
    public String specialistsPage(Model model) {
        model.addAttribute("specialists", specialistService.getAllSpecialists());
        return "specialists/list-specialists";
    }
}