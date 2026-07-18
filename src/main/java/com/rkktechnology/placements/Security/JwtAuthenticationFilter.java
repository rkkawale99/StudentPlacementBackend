package com.rkktechnology.placements.Security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    private final CustomUserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(

            HttpServletRequest request,

            HttpServletResponse response,

            FilterChain filterChain)

            throws ServletException, IOException {

        // Read Authorization Header
        String authHeader = request.getHeader("Authorization");

        // If Header Missing
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {

            filterChain.doFilter(request, response);

            return;

        }

        // Remove Bearer
        String jwt = authHeader.substring(7);

        // Extract Email
        String email = null;

        try {
            email = jwtService.extractUsername(jwt);
        } catch (io.jsonwebtoken.ExpiredJwtException e) {

            System.out.println("JWT Expired");

            filterChain.doFilter(request, response);
            return;
        }
        System.out.println("Username from JWT: " + email);

        // Authenticate User
        if (email != null
                && SecurityContextHolder.getContext().getAuthentication() == null) {

            UserDetails userDetails = userDetailsService.loadUserByUsername(email);
            System.out.println("User loaded: " + userDetails.getUsername());
            System.out.println("User loaded: " + userDetails.getAuthorities());

            if (jwtService.isTokenValid(jwt, userDetails)) {

                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(

                        userDetails,

                        null,

                        userDetails.getAuthorities());

                authToken.setDetails(

                        new WebAuthenticationDetailsSource()

                                .buildDetails(request));

                SecurityContextHolder

                        .getContext()

                        .setAuthentication(authToken);

            }
            System.out.println("Authentication Successfully");

        }

        filterChain.doFilter(request, response);

    }

}