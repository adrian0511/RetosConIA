package com.adrian.mindforge.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PlayerRequestDTO {

    private String username;
    private String email;

}
