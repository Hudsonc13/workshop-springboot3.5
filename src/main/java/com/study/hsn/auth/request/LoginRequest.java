package com.study.hsn.auth.request;


import jakarta.validation.constraints.NotEmpty;

public record LoginRequest(@NotEmpty(message = "Insira um Username!!") String email,
                           @NotEmpty(message = "Insira uma Senha!!") String senha) {
}
