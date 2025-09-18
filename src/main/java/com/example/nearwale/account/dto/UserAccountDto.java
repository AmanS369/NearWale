package com.example.nearwale.account.dto;

import com.example.nearwale.account.entity.Role;
import lombok.*;

import java.util.List;

@Builder
@Data
@AllArgsConstructor
public class UserAccountDto {

    private String email;

    private String password;

    private Long Id;

    private String name;

    private List<Role> roles;

    private String token;

}
