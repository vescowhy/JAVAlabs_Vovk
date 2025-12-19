package com.vetclinic.controllers.rest;

import com.vetclinic.entities.MedicalHistory;
import com.vetclinic.services.MedicalHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medical-histories")
@RequiredArgsConstructor
public class MedicalHistoryRestController {

    private final MedicalHistoryService medicalHistoryService;

    @GetMapping
    public List<MedicalHistory> getAllHistories() {
        return medicalHistoryService.getAllHistories();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicalHistory> getHistoryById(@PathVariable Long id) {
        return medicalHistoryService.getHistoryById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public MedicalHistory createHistory(@RequestBody MedicalHistory history) {
        return medicalHistoryService.createHistory(history);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MedicalHistory> updateHistory(@PathVariable Long id, @RequestBody MedicalHistory historyDetails) {
        try {
            MedicalHistory updatedHistory = medicalHistoryService.updateHistory(id, historyDetails);
            return ResponseEntity.ok(updatedHistory);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHistory(@PathVariable Long id) {
        medicalHistoryService.deleteHistory(id);
        return ResponseEntity.noContent().build();
    }
}