package com.example.ex_1.filter;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityFilter {
    //Com essa anotação, eu estou dizendo que essa clase está pronta para ser utilizada
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        //Como usaremos token, destativaremos o csrf quando estamos lidando com REST APIs
        return http.csrf((crsf -> crsf.disable()))
                //Será STATELESS, cada requisição é como se fosse uma nova
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(
                        auth -> auth
                                .requestMatchers(HttpMethod.GET, "/livros").permitAll()
                                .requestMatchers(HttpMethod.GET, "/livros/{id}").permitAll()
                                //.requestMatchers(HttpMethod.GET, "/livros/**").permitAll()
                                //Também posso passar desse jeito, pois diz que tem parâmetros
                                .requestMatchers(HttpMethod.POST, "/livros").permitAll()
                                .requestMatchers(HttpMethod.PUT, "/livros/{id}").permitAll()
                                .requestMatchers(HttpMethod.DELETE, "/livros/{id}").permitAll()
                )
                .build();
    }
}
