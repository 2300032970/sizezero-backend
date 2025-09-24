package com.klu.sizezero.controller;

import com.klu.sizezero.model.FitnessData;
import com.klu.sizezero.repository.FitnessDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api")
public class FitnessController {

    @Autowired
    private FitnessDataRepository fitnessDataRepository;

    @PostMapping("/fitness-data")
    public ResponseEntity<?> saveFitnessData(@RequestBody FitnessData data) {
        System.out.println("Received data: " + data);
        fitnessDataRepository.save(data);
        return ResponseEntity.ok("Fitness data saved successfully!");
    }
}