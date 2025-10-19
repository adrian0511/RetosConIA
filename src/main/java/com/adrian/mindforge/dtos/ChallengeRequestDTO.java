package com.adrian.mindforge.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ChallengeRequestDTO {

    private String topic;
    private String difficulty;

}
