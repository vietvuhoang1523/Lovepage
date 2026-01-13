package com.lovekmtrang.lovekmtrang.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserReponse {
    private Long id;
    private String username;
    private String displayName;
}
