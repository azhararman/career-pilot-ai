package com.careerpilot.auth.security;

import com.careerpilot.auth.jwt.JwtService;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import lombok.extern.slf4j.Slf4j;
import java.io.IOException;
@Component
@Slf4j
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtService jwtService;

    private final CustomUserDetailsService customUserDetailsService;
    public JwtAuthenticationFilter(
            JwtService jwtService,
            CustomUserDetailsService customUserDetailsService) {

        this.jwtService = jwtService;
        this.customUserDetailsService = customUserDetailsService;
    }
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }
        String jwt = authHeader.substring(7);
        try{
        String username = jwtService.extractUsername(jwt);
            if (username != null
                && SecurityContextHolder.getContext().getAuthentication() == null) {

                  UserDetails userDetails =
                                            customUserDetailsService.loadUserByUsername(username);

                   if (jwtService.isTokenValid(jwt, userDetails)) {

                              UsernamePasswordAuthenticationToken authentication =
                                                new UsernamePasswordAuthenticationToken(
                                                        userDetails,
                                                       null,
                                                        userDetails.getAuthorities()
                        );

                    authentication.setDetails(
                                  new WebAuthenticationDetailsSource()
                                  .buildDetails(request)
                       );

                    SecurityContextHolder.getContext()
                        .setAuthentication(authentication);
                  }
                }

           } catch (JwtException ex) {
            log.debug("Invalid JWT: {}", ex.getMessage());
            // Any JWT-related problem
           }
        filterChain.doFilter(request, response);
    }
}
