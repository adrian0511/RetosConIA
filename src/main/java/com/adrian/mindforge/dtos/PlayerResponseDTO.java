package com.adrian.mindforge.dtos;

import com.adrian.mindforge.models.Player;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PlayerResponseDTO {

    private Long id;
    private String username;
    private String email;
    private int score = 0;

    public PlayerResponseDTO(Player player) {
        this.score = player.getScore();
        this.id = player.getId();
        this.username = player.getUsername();
        this.email = player.getEmail();
    }
}
