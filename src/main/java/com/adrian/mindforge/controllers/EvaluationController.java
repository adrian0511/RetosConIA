package com.adrian.mindforge.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.adrian.mindforge.dtos.EvaluationRequestDTO;
import com.adrian.mindforge.dtos.EvaluationResponseDTO;
import com.adrian.mindforge.services.EvaluationService;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/evaluation")
public class EvaluationController {

    @Autowired
    private EvaluationService evaluationService;

    @PutMapping("/{id}")
    public ResponseEntity<EvaluationResponseDTO> evaluar(@RequestBody EvaluationRequestDTO requestDTO,
            @PathVariable Long id) {
        return ResponseEntity.ok(evaluationService.evaluar(requestDTO, id));
    }

}
