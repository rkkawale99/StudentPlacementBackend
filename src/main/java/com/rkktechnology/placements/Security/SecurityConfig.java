package com.rkktechnology.placements.Security;

import lombok.RequiredArgsConstructor;

import static org.springframework.security.config.Customizer.withDefaults;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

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

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {
	
	@Bean
	public CorsConfigurationSource corsConfigurationSource() {

	    CorsConfiguration configuration = new CorsConfiguration();

	    configuration.setAllowedOrigins(List.of("http://localhost:5173"));
	    configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
	    configuration.setAllowedHeaders(List.of("*"));
	    configuration.setAllowCredentials(true);

	    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
	    source.registerCorsConfiguration("/**", configuration);

	    return source;
	}

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    /**
     * Password Encoder
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Authentication Manager
     */
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration)
            throws Exception {

        return configuration.getAuthenticationManager();
    }

    /**
     * Spring Security Configuration
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http

                // Disable CSRF
                .csrf(csrf -> csrf.disable())
                .cors(withDefaults())

                // No Session (JWT)
                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS))

                // Authorization Rules
                .authorizeHttpRequests(auth -> auth

                        // Public APIs for all users
                		.requestMatchers("/api/auth/**").permitAll()
                		.requestMatchers("/api/users/**").permitAll()
                		.requestMatchers("/api/skills/**").permitAll()
                		.requestMatchers("/api/jobs/**").permitAll()
                		.requestMatchers("/api/applications/**").permitAll()
                		.requestMatchers("/api/notifications/**").permitAll()
                		.requestMatchers("/api/companies/update").permitAll()
                		.requestMatchers("/api/students/create").permitAll()
                		.requestMatchers("/api/companies/**").permitAll()



                		
                		
                		
                		//public API FOR STUDENT only 
                		.requestMatchers("/api/students/**").hasAuthority("STUDENT")
                		.requestMatchers("/api/departments").hasAuthority("STUDENT")
                		.requestMatchers("/api/student-skills/**").hasAuthority("STUDENT")
                		.requestMatchers("/api/interviews/student/**").hasAuthority("STUDENT")
                		.requestMatchers("/api/placement-results/**").hasAuthority("STUDENT")


                		
                		
                		//public API FOR COMPANY only 
                		.requestMatchers("/api/company/**").hasAuthority("COMPANY")
                		.requestMatchers("/api/placement-results/**").hasAuthority("COMPANY")
                		// .requestMatchers("/api/companies/**").hasAuthority("COMPANY")
                		.requestMatchers("/api/interviews/**").hasAuthority("COMPANY")
                		
                		//public API FOR Admin only 
                		.requestMatchers("/api/departments/**").hasAuthority("ADMIN")
                		.requestMatchers("/api/admins/**").hasAuthority("ADMIN")

                        // Everything else requires JWT
                        .anyRequest().authenticated()
                        

                )

                // Add JWT Filter
                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                );
        System.out.println("This is Done");

        return http.build();
    }

}