package com.dyaj.parking.config;

import com.dyaj.parking.dto.admin.GoogleUserInfo;
import com.dyaj.parking.entity.AppUser;
import com.dyaj.parking.exception.UnAuthorizedException;
import com.dyaj.parking.repository.AppUserRepository;
import com.dyaj.parking.service.GoogleTokenValidator;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Arrays;

@Component
public class GoogleAuthFilter extends OncePerRequestFilter {

    private static Logger logger = LoggerFactory.getLogger(GoogleAuthFilter.class);

    @Autowired
    private GoogleTokenValidator tokenValidator;

    @Autowired
    private AppUserRepository appUserRepository;

    @Value("${admin.email.lists}")
    private String adminEmails;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            try {
                GoogleUserInfo userInfo = tokenValidator.validateAccessToken(token);
                //register new user if not exists
                appUserRepository.findByEmail(userInfo.getEmail()).orElseGet(() -> {
                    AppUser newUser = new AppUser(userInfo.getEmail(), userInfo.getName());
                    return appUserRepository.save(newUser);
                });
                String fullPath = request.getRequestURI();
                logger.info("{} trying to access {}", userInfo.getEmail(), fullPath);
                logger.info(String.valueOf(userInfo));
                Boolean isAdmin = Arrays.stream(adminEmails.split(","))
                        .filter(email -> email.equals(userInfo.getEmail())).findFirst().isPresent();
                if(fullPath.startsWith("/admin") && !isAdmin){
                    response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "You are not authorized to access this resource");
                    return;
                }
            } catch (UnAuthorizedException e) {
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Missing or invalid Authorization header");
                return;
            }
            // Optionally set user info in SecurityContext
        } else {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Missing or invalid Authorization header");
            return;
        }
        filterChain.doFilter(request, response);
    }
}

