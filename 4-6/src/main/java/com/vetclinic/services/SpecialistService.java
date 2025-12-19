package com.vetclinic.services;

import com.vetclinic.entities.Specialist;
import com.vetclinic.repositories.SpecialistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SpecialistService {

    private final SpecialistRepository specialistRepository;

    public List<Specialist> getAllSpecialists() {
        return specialistRepository.findAll();
    }

    public Optional<Specialist> getSpecialistById(Long id) {
        return specialistRepository.findById(id);
    }

    public Specialist createSpecialist(Specialist specialist) {
        return specialistRepository.save(specialist);
    }

    public Specialist updateSpecialist(Long id, Specialist specialistDetails) {
        Specialist specialist = specialistRepository.findById(id).orElseThrow();
        specialist.setName(specialistDetails.getName());
        specialist.setSpecialization(specialistDetails.getSpecialization());
        return specialistRepository.save(specialist);
    }

    public void deleteSpecialist(Long id) {
        specialistRepository.deleteById(id);
    }
}