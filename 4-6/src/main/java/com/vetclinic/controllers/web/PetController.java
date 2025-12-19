package com.vetclinic.controllers.web;

import com.vetclinic.entities.Pet;
import com.vetclinic.entities.Specialist;
import com.vetclinic.services.PetService;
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
@RequestMapping("/web/pets")
@RequiredArgsConstructor
public class PetController {

    private final PetService petService;
    private final SpecialistService specialistService;

    @GetMapping("/new")
    public String showAddPetForm(Model model) {
        model.addAttribute("pet", new Pet());
        List<Specialist> specialists = specialistService.getAllSpecialists();
        model.addAttribute("specialists", specialists);
        return "pets/form-pet";
    }

    @PostMapping("/new")
    public String addPet(@ModelAttribute Pet pet) {
        petService.createPet(pet);
        return "redirect:/pets";
    }

    @GetMapping
    public String listPets(Model model) {
        List<Pet> pets = petService.getAllPets();
        model.addAttribute("pets", pets);
        return "pets/list-pets";
    }
}