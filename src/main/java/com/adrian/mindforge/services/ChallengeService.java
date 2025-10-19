package com.adrian.mindforge.services;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.adrian.mindforge.dtos.ChallengeRequestDTO;
import com.adrian.mindforge.dtos.ChallengeResponseDTO;
import com.adrian.mindforge.models.Challenge;
import com.adrian.mindforge.models.Evaluation;
import com.adrian.mindforge.models.Player;
import com.adrian.mindforge.repositories.ChallengeRepo;
import com.adrian.mindforge.repositories.PlayerRepo;

@Service
public class ChallengeService {

    @Autowired
    private ChallengeRepo challengeRepo;

    @Autowired
    private PlayerRepo playerRepo;

    @Autowired
    private AiService aiService;

    public ChallengeResponseDTO generarReto(ChallengeRequestDTO challengeRequestDTO, Long player_id) {

        Player p = playerRepo.findById(player_id).get();

        Challenge challenge = new Challenge();
        Pageable page = PageRequest.of(0, 10);
        List<String> retosPrevios = challengeRepo.findUltimosTitulos(page);
        Map<String, Object> json = aiService.generarReto(challengeRequestDTO.getTopic(),
                challengeRequestDTO.getDifficulty(),
                String.join(",", retosPrevios));

        challenge.setDescription((String) json.get("descripcion"));
        challenge.setDifficulty((String) json.get("nivel"));
        challenge.setInstrucciones((String) json.get("instrucciones"));
        challenge.setTopic((String) json.get("titulo"));

        Evaluation e = new Evaluation();
        e.setChallenge(challenge);
        e.setEstado("PENDIENTE");
        challenge.setEvaluation(e);

        p.addChallenge(challenge);

        return new ChallengeResponseDTO(challengeRepo.save(challenge));
    }

    public ChallengeResponseDTO findById(Long id) {
        return new ChallengeResponseDTO(challengeRepo.findById(id).get());
    }

    public List<ChallengeResponseDTO> findAll() {
        return challengeRepo.findAll()
                .stream()
                .map(c -> new ChallengeResponseDTO(c))
                .collect(Collectors.toList());
    }
}
