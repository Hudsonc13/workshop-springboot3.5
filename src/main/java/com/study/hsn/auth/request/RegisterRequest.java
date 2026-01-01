package com.study.hsn.auth.request;

import jakarta.validation.constraints.NotEmpty;

public record RegisterRequest(@NotEmpty(message = "Insira um nome!!") String nome,
                              @NotEmpty(message = "Insira um email!!") String email,
                              @NotEmpty(message = "Insira uma senha!!") String senha) {
}
