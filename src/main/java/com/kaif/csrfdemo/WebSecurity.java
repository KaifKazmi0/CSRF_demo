package com.kaif.csrfdemo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class WebSecurity {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http){
        http
                .csrf(csrf ->csrf.disable())
        .authorizeHttpRequests(auth ->
                auth.requestMatchers(HttpMethod.GET,"/api/public").permitAll()
                        .requestMatchers(HttpMethod.POST,"/api/postMethod").permitAll()
                        .anyRequest().authenticated());

        return http.build();
    }
}
