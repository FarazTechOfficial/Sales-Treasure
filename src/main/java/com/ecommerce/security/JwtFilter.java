package com.ecommerce.security;

import com.ecommerce.entities.User;
import com.ecommerce.helper.AuthUtil;
import com.ecommerce.repositories.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Component
@Slf4j
@AllArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    private final AuthUtil authUtil;
    private final UserRepository userRepository;
    private final HandlerExceptionResolver handlerExceptionResolver;
    private final AntPathMatcher pathMatcher = new AntPathMatcher();

    // Define public URLs that don't need authentication
    private final List<String> PUBLIC_URLS = Arrays.asList(
            "/terms",
            "/swagger-ui/**",
            "/swagger-ui.html",
            "/webjars/**",
            "/swagger-resources/**",
            "/v3/api-docs/**",
            "/v3/api-docs",
            "/api-docs/**",
            "/swagger-config",
            "/favicon.ico",
            "/error",
            "/auth/**",
            "/users/**"
    );

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        try {
            String uri = request.getRequestURI();
            log.info("Incoming Request: {}", uri);

            // Check if the current request URI matches any public URL pattern
            boolean isPublicUrl = PUBLIC_URLS.stream()
                    .anyMatch(pattern -> pathMatcher.match(pattern, uri));

            if (isPublicUrl) {
                log.debug("Public URL accessed: {}", uri);
                filterChain.doFilter(request, response);
                return;
            }

            // JWT logic for protected endpoints
            final String authorization = request.getHeader("Authorization");
            if (authorization == null || !authorization.startsWith("Bearer ")) {
                log.debug("No valid Authorization header found for protected URL: {}", uri);
                filterChain.doFilter(request, response);
                return;
            }

            String token = authorization.substring(7);
            String userEmail = authUtil.getUserEmailByToken(token);

            if (userEmail != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                User user = userRepository.findByEmail(userEmail)
                        .orElseThrow(() -> new RuntimeException("User not found: " + userEmail));

                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(authToken);

                log.debug("User authenticated: {}", userEmail);
            }

            filterChain.doFilter(request, response);

        } catch (Exception ex) {
            log.error("Error in JWT filter: ", ex);
            handlerExceptionResolver.resolveException(request, response, null, ex);
        }
    }
}