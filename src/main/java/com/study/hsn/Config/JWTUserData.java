package com.study.hsn.Config;


import lombok.Builder;

@Builder
public record JWTUserData(Long id, String email) {
}
