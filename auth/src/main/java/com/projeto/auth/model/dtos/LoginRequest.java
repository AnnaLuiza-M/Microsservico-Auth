package com.projeto.auth.model.dtos;

public record LoginRequest(
        String email,
        String senha
) {
}
