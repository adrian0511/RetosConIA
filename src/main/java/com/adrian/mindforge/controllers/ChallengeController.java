package com.adrian.mindforge.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.adrian.mindforge.dtos.ChallengeRequestDTO;
import com.adrian.mindforge.dtos.ChallengeResponseDTO;
import com.adrian.mindforge.services.ChallengeService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/challenge")
public class ChallengeController {

    @Autowired
    private ChallengeService challengeService;

    @PostMapping("/{id}/generar")
    public ResponseEntity<ChallengeResponseDTO> getMethodName(
            @RequestBody ChallengeRequestDTO requestDTO,
            @PathVariable Long id) {
        return ResponseEntity.ok(challengeService.generarReto(requestDTO, id));
    }

    @GetMapping()
    public ResponseEntity<List<ChallengeResponseDTO>> getAll() {
        return ResponseEntity.ok(challengeService.findAll());
    }

}
