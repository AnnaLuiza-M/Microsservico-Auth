package com.projeto.auth.model.dtos;

import com.projeto.auth.model.enums.Role;

public record RegisterRequest(

        String email,
        String senha,
        Role role
) { }
