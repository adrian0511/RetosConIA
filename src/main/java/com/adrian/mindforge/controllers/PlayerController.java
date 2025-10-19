package com.adrian.mindforge.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.adrian.mindforge.dtos.PlayerRequestDTO;
import com.adrian.mindforge.dtos.PlayerResponseDTO;
import com.adrian.mindforge.services.PlayerService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/player")
public class PlayerController {

    @Autowired
    private PlayerService playerService;

    @PostMapping()
    public ResponseEntity<PlayerResponseDTO> crearPlayer(
            @RequestBody PlayerRequestDTO playerRequestDTO) {
        return ResponseEntity.ok(playerService.crearPlayer(playerRequestDTO));
    }

    @GetMapping
    public ResponseEntity<List<PlayerResponseDTO>> getAll() {
        return ResponseEntity.ok(playerService.findAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<PlayerResponseDTO> editPlayer(
            @RequestBody PlayerRequestDTO playerRequestDTO,
            @PathVariable Long id) {
        return ResponseEntity.ok(playerService.editarPlayer(playerRequestDTO, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPlayer(@PathVariable Long id) {
        playerService.eliminarPlayer(id);
        return ResponseEntity.noContent().build();
    }
}
