package com.formation.security;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Map;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloController {

    @GetMapping("/public/hello")
    public String hello() {
        return "Bonjour, je suis un endpoint PUBLIC";
    }

    /*
     * Spring MVC injecte l'Authentication du SecurityContext courant.
     * C'est exactement le meme objet que SecurityContextHolder.getContext().getAuthentication().
     */
    @GetMapping("/private/me")
    public Map<String, Object> me(Authentication authentication) {
        Authentication depuisLeHolder = SecurityContextHolder.getContext().getAuthentication();

        List<String> authorities = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();

        return Map.of(
                "username", authentication.getName(),
                "authorities", authorities,
                "typeAuthentication", authentication.getClass().getSimpleName(),
                "typePrincipal", authentication.getPrincipal().getClass().getSimpleName(),
                "memeObjetQueLeHolder", authentication == depuisLeHolder
        );
    }
    @GetMapping("/public/time")
    public LocalDateTime getTime (){
        return LocalDateTime.now(ZoneId.systemDefault());
    }
}
