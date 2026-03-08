package com.challenge.forohub.infra.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class TokenService {

    private static final String SECRET = "12345678";

    public String generarToken(String login){

        Algorithm algorithm = Algorithm.HMAC256(SECRET);

        return JWT.create()
                .withIssuer("forohub")
                .withSubject(login)
                .withExpiresAt(fechaExpiracion())
                .sign(algorithm);
    }

    public String getSubject(String token){

        Algorithm algorithm = Algorithm.HMAC256(SECRET);

        return JWT.require(algorithm)
                .withIssuer("forohub")
                .build()
                .verify(token)
                .getSubject();
    }

    private Instant fechaExpiracion(){
        return LocalDateTime.now()
                .plusHours(2)
                .toInstant(ZoneOffset.of("-06:00"));
    }
}