package com.vetclinic.services;

import com.vetclinic.entities.MedicalHistory;
import com.vetclinic.repositories.MedicalHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MedicalHistoryService {

    private final MedicalHistoryRepository medicalHistoryRepository;

    public List<MedicalHistory> getAllHistories() {
        return medicalHistoryRepository.findAll();
    }

    public Optional<MedicalHistory> getHistoryById(Long id) {
        return medicalHistoryRepository.findById(id);
    }

    public MedicalHistory createHistory(MedicalHistory history) {
        return medicalHistoryRepository.save(history);
    }

    public MedicalHistory updateHistory(Long id, MedicalHistory historyDetails) {
        MedicalHistory history = medicalHistoryRepository.findById(id).orElseThrow();
        history.setDiagnosis(historyDetails.getDiagnosis());
        history.setTreatmentDate(historyDetails.getTreatmentDate());
        return medicalHistoryRepository.save(history);
    }

    public void deleteHistory(Long id) {
        medicalHistoryRepository.deleteById(id);
    }
}