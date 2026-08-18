package com.lms.learning_management_system.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class SecurityConfig {

    @Autowired
    private JwtFilter jwtFilter;

    @Autowired
    private JwtAuthenticationEntryPoint authenticationEntryPoint;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .cors(cors ->
                        cors.configurationSource(
                                corsConfigurationSource()
                        )
                )

                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )

                .exceptionHandling(exception ->
                        exception.authenticationEntryPoint(
                                authenticationEntryPoint
                        )
                )

                .authorizeHttpRequests(auth -> auth

                        // Allow browser CORS preflight requests
                        .requestMatchers(
                                HttpMethod.OPTIONS,
                                "/**"
                        ).permitAll()

                        // Public APIs
                        .requestMatchers(
                                "/api/auth/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/v3/api-docs/**",
                                "/v3/api-docs"
                        ).permitAll()

                        // Lesson progress for logged-in students
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/lesson-progress/**"
                        ).authenticated()

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/lesson-progress/**"
                        ).authenticated()

                        // Assignment submission endpoints
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/assignment-submissions/me"
                        ).authenticated()

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/assignment-submissions/assignments/**"
                        ).authenticated()

                        // Only admins can view every student's submission
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/assignment-submissions/**"
                        ).hasRole("ADMIN")

                        // Only admins can grade submissions
                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/assignment-submissions/**"
                        ).hasRole("ADMIN")

                        // Quiz attempts for logged-in students
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/quiz-attempts/**"
                        ).authenticated()

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/quiz-attempts/**"
                        ).authenticated()

                        // Logged-in users can view LMS learning data
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/courses/**",
                                "/api/lessons/**",
                                "/api/assignments/**",
                                "/api/quizzes/**",
                                "/api/certificates/**",
                                "/api/dashboard/**"
                        ).authenticated()

                        // Logged-in user profile
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/users/me"
                        ).authenticated()

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/users/me"
                        ).authenticated()

                        // Only admins can create, update, or delete LMS data
                        .requestMatchers(
                                "/api/users/**",
                                "/api/courses/**",
                                "/api/lessons/**",
                                "/api/assignments/**",
                                "/api/quizzes/**",
                                "/api/questions/**",
                                "/api/certificates/**"
                        ).hasRole("ADMIN")

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/enrollments/me"
                        ).authenticated()

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/enrollments/courses/**"
                        ).authenticated()

                        .requestMatchers(
                                "/api/enrollments/**"
                        ).hasRole("ADMIN")

                        // Any remaining endpoint requires a valid JWT
                        .anyRequest().authenticated()
                );

        http.addFilterBefore(
                jwtFilter,
                UsernamePasswordAuthenticationFilter.class
        );

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration configuration =
                new CorsConfiguration();

        configuration.setAllowedOrigins(
                List.of("http://localhost:5173")
        );

        configuration.setAllowedMethods(
                List.of(
                        "GET",
                        "POST",
                        "PUT",
                        "DELETE",
                        "OPTIONS"
                )
        );

        configuration.setAllowedHeaders(
                List.of(
                        "Authorization",
                        "Content-Type",
                        "Accept"
                )
        );

        configuration.setExposedHeaders(
                List.of("Authorization")
        );

        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration(
                "/**",
                configuration
        );

        return source;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config)
            throws Exception {

        return config.getAuthenticationManager();
    }
}