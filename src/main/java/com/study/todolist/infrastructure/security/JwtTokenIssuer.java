package com.study.todolist.infrastructure.security;

import java.time.Clock;
import java.time.Instant;
import java.util.Collection;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import com.study.todolist.application.port.TokenIssuer;

@Service
public class JwtTokenIssuer implements TokenIssuer {
    private final JwtEncoder jwtEncoder;
    private final Clock clock;

    @Value("${spring.application.name}")
    private String appName;

    public JwtTokenIssuer(JwtEncoder jwtEncoder, Clock clock) {
        this.jwtEncoder = jwtEncoder;
        this.clock = clock;
    }

    @Override
    public String issueToken(String subject, Collection<String> authorities) {
        Instant now = clock.instant();
        Instant expiresAt = now.plusSeconds(3600);
        String scopes = authorities == null ? "" : authorities.stream().collect(Collectors.joining(" "));

        var claims = JwtClaimsSet.builder()
            .issuer(appName)
            .issuedAt(now)
            .expiresAt(expiresAt)
            .subject(subject)
            .claim("scope", scopes)
            .build();

        return jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
    }
}
