package com.adrian.mindforge.models;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "evaluations")
@Data
@NoArgsConstructor
public class Evaluation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Lob
    private String playerAnswer;
    @Lob
    private String aiFeedback;
    private int score;
    private String estado;
    private LocalDateTime evaluatedAt = LocalDateTime.now();

    @OneToOne
    @JoinColumn(name = "challenge_id")
    private Challenge challenge;

}
