package com.formation.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    /*
     * Des qu'un bean SecurityFilterChain existe, Spring Boot n'installe plus
     * sa chaine par defaut ("defaultSecurityFilterChain") : c'est la notre qui s'applique.
     */
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // 1) AUTORISATION : qui a le droit d'acceder a quoi ?
            //    Les regles sont lues DANS L'ORDRE : la premiere qui correspond gagne.
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/public/**").permitAll()
                .requestMatchers("/error").permitAll()      // evite le piege du /error?continue
                .anyRequest().authenticated()               // tout le reste : connecte obligatoire
            )
            // 2) AUTHENTIFICATION : comment l'utilisateur prouve qui il est ?
            .formLogin(Customizer.withDefaults())   // formulaire /login (navigateur)
            .httpBasic(Customizer.withDefaults());  // en-tete Authorization: Basic (curl, Postman...)

        return http.build();
    }
}
