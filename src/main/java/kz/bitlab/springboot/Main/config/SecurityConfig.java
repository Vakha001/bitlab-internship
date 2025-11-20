package kz.bitlab.springboot.Main.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(
                        auth -> auth
                                .requestMatchers("/user/create").permitAll()
                                .requestMatchers("/user/sign-in").permitAll()
                                .requestMatchers("/user/refresh-token").permitAll()

                                .requestMatchers("/api/courses").hasRole("ADMIN")
                                .requestMatchers("/api/courses/**").hasRole("ADMIN")

                                .requestMatchers("/api/chapters").hasRole("ADMIN")
                                .requestMatchers("/api/chapters/**").hasRole("ADMIN")

                                .requestMatchers("/api/lessons").hasRole("ADMIN")
                                .requestMatchers("/api/lessons/**").hasRole("ADMIN")

                                .requestMatchers("/file/download/**").hasAnyRole("ADMIN", "TEACHER", "USER")
                                .requestMatchers("/file/upload").hasAnyRole("ADMIN", "TEACHER")
                                .anyRequest().authenticated()
                )
                .sessionManagement(
                        session -> session
                                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .oauth2ResourceServer(o ->
                        o.jwt(jwtConfigurer -> jwtConfigurer.jwtAuthenticationConverter(keycloakRoleConverter())));

        return httpSecurity.build();
    }

    @Bean
    public BCryptPasswordEncoder bCryptPasswordEncoder() {

        return new BCryptPasswordEncoder();
    }

    @Bean
    public KeycloakRoleConverter keycloakRoleConverter() {

        return new KeycloakRoleConverter();
    }


}
