package com.klef.ms.sdp.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.klef.ms.sdp.service.UserServiceImpl;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserServiceImpl userService;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain chain)
            throws ServletException, IOException {

        String path = request.getServletPath();

        // Public APIs
        boolean publicEndpoint =
                path.equals("/user/")
                || path.equals("/user/test")
                || path.equals("/user/register")
                || path.equals("/user/login")
                || path.startsWith("/swagger-ui")
                || path.startsWith("/v3/api-docs");

        if (publicEndpoint) {

            chain.doFilter(request, response);
            return;
        }

        // Get Authorization header
        String header =
                request.getHeader("Authorization");

        if (header == null
                || !header.startsWith("Bearer ")) {

            sendErrorResponse(
                    response,
                    401,
                    "Authorization header is missing or invalid"
            );

            return;
        }

        // Extract token
        String token =
                header.substring(7).trim();

        try {

            // Extract email from token
            String username =
                    jwtUtil.extractUsername(token);

            if (SecurityContextHolder
                    .getContext()
                    .getAuthentication() == null) {

                // Load user from database
                UserDetails userDetails =
                        userService.loadUserByUsername(username);

                // Validate token
                if (userDetails != null
                        && jwtUtil.validateToken(
                                token,
                                userDetails)) {

                    UsernamePasswordAuthenticationToken
                            authToken =
                            new UsernamePasswordAuthenticationToken(
                                    userDetails,
                                    null,
                                    userDetails.getAuthorities()
                            );

                    authToken.setDetails(
                            new WebAuthenticationDetailsSource()
                                    .buildDetails(request)
                    );

                    SecurityContextHolder
                            .getContext()
                            .setAuthentication(authToken);

                } else {

                    sendErrorResponse(
                            response,
                            401,
                            "Invalid or expired token"
                    );

                    return;
                }
            }

        } catch (Exception e) {

            sendErrorResponse(
                    response,
                    401,
                    "Invalid token"
            );

            return;
        }

        chain.doFilter(request, response);
    }

    // =========================
    // ERROR RESPONSE
    // =========================
    private void sendErrorResponse(
            HttpServletResponse response,
            int status,
            String message)
            throws IOException {

        response.setStatus(status);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String jsonResponse =
                "{\"error\":\"Unauthorized\","
                + "\"message\":\""
                + message
                + "\"}";

        response.getWriter()
                .write(jsonResponse);
    }
}