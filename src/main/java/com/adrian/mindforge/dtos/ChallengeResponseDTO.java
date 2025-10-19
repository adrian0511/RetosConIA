package com.adrian.mindforge.dtos;

import com.adrian.mindforge.models.Challenge;

import lombok.Data;

@Data
public class ChallengeResponseDTO {
    private String topic;
    private String description;
    private String difficulty;
    private String instrucciones;
    private String estado;

    public ChallengeResponseDTO(Challenge challenge) {
        this.topic = challenge.getTopic();
        this.description = challenge.getDescription();
        this.difficulty = challenge.getDifficulty();
        this.instrucciones = challenge.getInstrucciones();
        this.estado = challenge.getEvaluation().getEstado();
    }

}
