package com.betacom.ve.configuration;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.core.authority.SimpleGrantedAuthority;

import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;

import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            JwtAuthenticationConverter jwtAuthenticationConverter
    ) throws Exception {

        return http
            .csrf(csrf -> csrf.disable())

            .sessionManagement(session ->
                session.sessionCreationPolicy(
                    SessionCreationPolicy.STATELESS
                )
            )

            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/rest/veicolo/public/**").permitAll()
				.requestMatchers("/rest/veicolo/categorie/public/**").permitAll()
				.requestMatchers("/rest/veicolo/colore/public/**").permitAll()
				.requestMatchers("/rest/veicolo/alimentazione/public/**").permitAll()
				.requestMatchers("/rest/veicolo/sospenzione/public/**").permitAll()
				.requestMatchers("/rest/veicolo/tipoVeicolo/public/**").permitAll()
				.requestMatchers("/rest/veicolo/marca/public/**").permitAll()
				.requestMatchers("/rest/veicolo/public/**").permitAll()

				.requestMatchers("/rest/veicolo/tipoVeicolo/admin/**").hasRole("ADMIN")
				.requestMatchers("/rest/veicolo/macchina/admin/**").hasRole("ADMIN")
                .requestMatchers("/rest/veicolo/moto/admin/**").hasRole("ADMIN")
                .requestMatchers("/rest/veicolo/bici/admin/**").hasRole("ADMIN")
                .requestMatchers("/swagger-ui/**","/swagger-ui.html","/v3/api-docs/**").permitAll()
                .anyRequest().authenticated()
            )
            .oauth2ResourceServer(oauth2 ->
                oauth2.jwt(jwt ->
                    jwt.jwtAuthenticationConverter(
                        jwtAuthenticationConverter
                    )
                )
            )
            .build();
    }

    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter() {

        JwtAuthenticationConverter converter =
                new JwtAuthenticationConverter();

        converter.setJwtGrantedAuthoritiesConverter(jwt -> {

            String role = jwt.getClaimAsString("role");
            if (role == null || role.isBlank()) {
                return List.of();
            }
            if (!role.equals("USER") && !role.equals("ADMIN")) {
                return List.of();
            }
            return List.of(
                new SimpleGrantedAuthority("ROLE_" + role)
            );
        });

        return converter;
    }
}