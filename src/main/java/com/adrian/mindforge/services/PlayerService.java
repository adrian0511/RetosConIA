package com.adrian.mindforge.services;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.adrian.mindforge.dtos.PlayerRequestDTO;
import com.adrian.mindforge.dtos.PlayerResponseDTO;
import com.adrian.mindforge.models.Challenge;
import com.adrian.mindforge.models.Player;
import com.adrian.mindforge.repositories.PlayerRepo;

@Service
public class PlayerService {

    @Autowired
    private PlayerRepo playerRepo;

    public PlayerResponseDTO crearPlayer(PlayerRequestDTO playerDTO) {
        Player p = new Player();
        List<Challenge> challenges = new ArrayList<>();
        p.setScore(0);
        p.setEmail(playerDTO.getEmail());
        p.setUsername(playerDTO.getUsername());
        p.setChallenges(challenges);

        return new PlayerResponseDTO(playerRepo.save(p));
    }

    public List<PlayerResponseDTO> findAll() {
        return playerRepo.findAll()
                .stream()
                .map(p -> new PlayerResponseDTO(p))
                .collect(Collectors.toList());
    }

    public PlayerResponseDTO editarPlayer(PlayerRequestDTO playerRequestDTO, Long id) {
        Player p = playerRepo.findById(id).map(player -> {
            player.setEmail(playerRequestDTO.getEmail());
            player.setUsername(playerRequestDTO.getUsername());

            return player;
        }).get();

        return new PlayerResponseDTO(playerRepo.save(p));
    }

    public void eliminarPlayer(Long id) {
        playerRepo.delete(playerRepo.findById(id).get());
    }
}
