package com.study.hsn.Config;


import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.study.hsn.Usuario.Usuario;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Optional;

@Component
public class TokenConfig {

    private String secret = "tokentest";

    public String generateToken(Usuario user){


        Algorithm algorithmm = Algorithm.HMAC256(secret);

        return JWT.create()
                .withClaim("Id", user.getId())
                .withSubject(user.getEmail())
                .withExpiresAt(Instant.now().plusSeconds(80000))
                .withIssuedAt(Instant.now())
                .sign(algorithmm);
    }


    public Optional<JWTUserData> validateToken(String token) {

        try{

            Algorithm algorithmm = Algorithm.HMAC256(secret);


            DecodedJWT decoder = JWT
                    .require(algorithmm)
                    .build().verify(token);


            return Optional.of(JWTUserData
                    .builder()
                    .id(decoder.getClaim("id").asLong())
                    .email(decoder.getSubject())
                    .build());

        } catch (JWTVerificationException e) {
            return Optional.empty();
        }

    }
}
