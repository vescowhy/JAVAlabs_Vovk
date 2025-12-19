package com.vetclinic.controllers.web;

import com.vetclinic.entities.Owner;
import com.vetclinic.services.OwnerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/web/owners")
@RequiredArgsConstructor
public class OwnerController {

    private final OwnerService ownerService;

    @GetMapping("/new")
    public String showAddOwnerForm(Model model) {
        model.addAttribute("owner", new Owner());
        return "owners/form-owner";
    }

    @PostMapping("/new")
    public String addOwner(@ModelAttribute Owner owner) {
        ownerService.createOwner(owner);
        return "redirect:/owners";
    }

    @GetMapping
    public String listOwners(Model model) {
        List<Owner> owners = ownerService.getAllOwners();
        model.addAttribute("owners", owners);
        return "owners/list-owners";
    }
}