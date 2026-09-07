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


    // =====================================================
    // SECURITY FILTER CHAIN
    // =====================================================

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http)
            throws Exception {

        http

                // Disable CSRF because we are using JWT
                .csrf(csrf ->
                        csrf.disable()
                )


                // Enable CORS
                .cors(cors ->
                        cors.configurationSource(
                                corsConfigurationSource()
                        )
                )


                // JWT = stateless authentication
                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )


                // Handle unauthorized requests
                .exceptionHandling(exception ->
                        exception.authenticationEntryPoint(
                                authenticationEntryPoint
                        )
                )


                // =================================================
                // API AUTHORIZATION RULES
                // =================================================

                .authorizeHttpRequests(auth -> auth


                        // =================================================
                        // CORS PREFLIGHT
                        // =================================================

                        .requestMatchers(
                                HttpMethod.OPTIONS,
                                "/**"
                        ).permitAll()


                        // =================================================
                        // PUBLIC ENDPOINTS
                        // =================================================

                        .requestMatchers(
                                "/api/auth/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/v3/api-docs/**",
                                "/v3/api-docs"
                        ).permitAll()


                        // =================================================
                        // ADMIN PORTAL
                        // =================================================

                        .requestMatchers(
                                "/api/admin/**"
                        ).hasRole("ADMIN")


                        // =================================================
                        // LESSON PROGRESS
                        // =================================================

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/lesson-progress/**"
                        ).authenticated()

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/lesson-progress/**"
                        ).authenticated()


                        // =================================================
                        // ASSIGNMENT SUBMISSIONS
                        // =================================================


                        // Student views their own submissions
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/assignment-submissions/me"
                        ).authenticated()


                        // Student submits or updates an assignment
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/assignment-submissions/assignments/**"
                        ).authenticated()


                        // Instructor + Admin view submissions
                        // belonging to one assignment
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/assignment-submissions/assignment/**"
                        ).hasAnyRole(
                                "INSTRUCTOR",
                                "ADMIN"
                        )


                        // Instructor + Admin grade a submission
                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/assignment-submissions/*/grade"
                        ).hasAnyRole(
                                "INSTRUCTOR",
                                "ADMIN"
                        )


                        // Admin views every assignment submission
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/assignment-submissions"
                        ).hasRole("ADMIN")


                        // =================================================
                        // QUIZ ATTEMPTS
                        // =================================================

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/quiz-attempts/admin/**"
                        ).hasRole("ADMIN")

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/quiz-attempts/**"
                        ).authenticated()

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/quiz-attempts/**"
                        ).hasAnyRole(
                                "INSTRUCTOR",
                                "ADMIN"
                        )


                        // =================================================
                        // VIEW LMS LEARNING DATA
                        // =================================================

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/courses/**",
                                "/api/lessons/**",
                                "/api/assignments/**",
                                "/api/quizzes/**",
                                "/api/certificates/**",
                                "/api/dashboard/**"
                        ).authenticated()


                        // =================================================
                        // LOGGED-IN USER PROFILE
                        // =================================================

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/users/me"
                        ).authenticated()

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/users/me"
                        ).authenticated()

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/certificates/me/courses/**"
                        ).authenticated()


                        // =================================================
                        // INSTRUCTOR + ADMIN QUIZ MANAGEMENT
                        // =================================================

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/quizzes/**"
                        ).hasAnyRole(
                                "ADMIN",
                                "INSTRUCTOR"
                        )

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/quizzes/**"
                        ).hasAnyRole(
                                "ADMIN",
                                "INSTRUCTOR"
                        )

                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/quizzes/**"
                        ).hasAnyRole(
                                "ADMIN",
                                "INSTRUCTOR"
                        )


                        // =================================================
                        // INSTRUCTOR + ADMIN QUESTION MANAGEMENT
                        // =================================================

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/questions/**"
                        ).hasAnyRole(
                                "ADMIN",
                                "INSTRUCTOR"
                        )

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/questions/**"
                        ).hasAnyRole(
                                "ADMIN",
                                "INSTRUCTOR"
                        )

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/questions/**"
                        ).hasAnyRole(
                                "ADMIN",
                                "INSTRUCTOR"
                        )

                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/questions/**"
                        ).hasAnyRole(
                                "ADMIN",
                                "INSTRUCTOR"
                        )


                        // =================================================
                        // INSTRUCTOR STUDENTS
                        // =================================================

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/enrollments/instructor/students"
                        ).hasAnyRole(
                                "INSTRUCTOR",
                                "ADMIN"
                        )


                        // =================================================
                        // STUDENT ENROLLMENT
                        // =================================================

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/enrollments/me"
                        ).authenticated()

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/enrollments/courses/**"
                        ).authenticated()


                        // =================================================
                        // ADMIN-ONLY LMS MANAGEMENT
                        // =================================================

                        .requestMatchers(
                                "/api/users/**",
                                "/api/courses/**",
                                "/api/lessons/**",
                                "/api/assignments/**",
                                "/api/certificates/**"
                        ).hasRole("ADMIN")


                        // Remaining enrollment APIs are Admin-only
                        .requestMatchers(
                                "/api/enrollments/**"
                        ).hasRole("ADMIN")


                        // =================================================
                        // FALLBACK
                        // =================================================

                        // Any remaining endpoint needs a valid JWT
                        .anyRequest()
                        .authenticated()
                );


        // Add JWT filter before Spring username/password filter
        http.addFilterBefore(
                jwtFilter,
                UsernamePasswordAuthenticationFilter.class
        );


        return http.build();
    }


    // =====================================================
    // CORS CONFIGURATION
    // =====================================================

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration configuration =
                new CorsConfiguration();


        // React frontend
        configuration.setAllowedOrigins(
                List.of(
                        "http://localhost:5173",
                        "https://lms-frontend-nine-ecru.vercel.app"
                )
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
                List.of(
                        "Authorization"
                )
        );


        configuration.setAllowCredentials(
                true
        );


        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();


        source.registerCorsConfiguration(
                "/**",
                configuration
        );


        return source;
    }


    // =====================================================
    // PASSWORD ENCODER
    // =====================================================

    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }


    // =====================================================
    // AUTHENTICATION MANAGER
    // =====================================================

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config)
            throws Exception {

        return config.getAuthenticationManager();
    }
}