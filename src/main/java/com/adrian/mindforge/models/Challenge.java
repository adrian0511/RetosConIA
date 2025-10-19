package com.adrian.mindforge.models;

import java.time.LocalDateTime;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "challenges")
@Data
@NoArgsConstructor
public class Challenge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String topic;
    @Lob
    private String description;
    private String difficulty;
    @Lob
    private String instrucciones;
    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "player_id")
    private Player player;

    @OneToOne(mappedBy = "challenge", cascade = CascadeType.ALL)
    private Evaluation evaluation;

    public void setEvaluation(Evaluation e) {
        if (e == null) {
            if (this.evaluation != null) {
                this.evaluation.setChallenge(null);
            }
        } else {
            e.setChallenge(this);
        }

        this.evaluation = e;
    }
}
