package com.adrian.mindforge.services;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.adrian.mindforge.dtos.ChallengeResponseDTO;
import com.adrian.mindforge.dtos.EvaluationRequestDTO;
import com.adrian.mindforge.dtos.EvaluationResponseDTO;
import com.adrian.mindforge.models.Evaluation;
import com.adrian.mindforge.repositories.EvaluationRepo;

@Service
public class EvaluationService {

    @Autowired
    private EvaluationRepo evaluationRepo;

    @Autowired
    private ChallengeService challengeService;

    @Autowired
    private AiService aiService;

    public EvaluationResponseDTO evaluar(EvaluationRequestDTO requestDTO, Long id) {
        ChallengeResponseDTO c = challengeService.findById(id);

        Evaluation e = evaluationRepo.findById(id).get();
        Map<String, Object> json = aiService.evaluar(c.getDescription(), c.getInstrucciones(),
                requestDTO.getPlayerAnswer());

        e.setAiFeedback((String) json.get("feedback"));
        e.setScore((int) json.get("score"));
        e.setEstado("COMPLETADO");
        e.setPlayerAnswer(requestDTO.getPlayerAnswer());

        return new EvaluationResponseDTO(evaluationRepo.save(e));

    }
}
