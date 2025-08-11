package com.ayush.tasktracker.config;

import com.ayush.tasktracker.service.CustomOAuth2UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final CustomOAuth2UserService customOAuth2UserService;
    private final FrontendProperties frontendProperties;

    @Autowired
    public SecurityConfig(CustomOAuth2UserService customOAuth2UserService, FrontendProperties frontendProperties) {
        this.customOAuth2UserService = customOAuth2UserService;
        this.frontendProperties = frontendProperties;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/error", "/public/**" , "/api/users" , "/login/**", "/oauth2/**").permitAll()
                        .anyRequest().authenticated()
                )
                .oauth2Login(oauth -> oauth
                        .loginPage("/oauth2/authorization/google")
                        .userInfoEndpoint(userInfo -> userInfo
                                .userService(customOAuth2UserService)
                        )
                        .defaultSuccessUrl(frontendProperties.getRedirectUrl(), true)
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("http://localhost:8080/login/oauth2/code/google")
                        .permitAll()
                );

        return http.build();
    }
}
