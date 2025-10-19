package com.adrian.mindforge.dtos;

import com.adrian.mindforge.models.Evaluation;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class EvaluationResponseDTO {

    private String playerAnswer;
    private String aiFeedback;
    private int score;

    public EvaluationResponseDTO(Evaluation e) {
        this.playerAnswer = e.getPlayerAnswer();
        this.aiFeedback = e.getAiFeedback();
        this.score = e.getScore();
    }

}
