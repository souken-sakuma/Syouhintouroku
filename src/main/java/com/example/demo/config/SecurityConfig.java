package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
public class SecurityConfig {

	 @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

	        http
	            .authorizeHttpRequests(auth -> auth
	                .anyRequest().permitAll()
	            )
	            .formLogin(login -> login
	                .loginPage("/login")              // ← 自作ログイン画面を使う
	                .loginProcessingUrl("/login")
	                .failureUrl("/login?error")       // ← エラー時に戻す
	                .permitAll()
	            );

	        return http.build();
	    }
	}