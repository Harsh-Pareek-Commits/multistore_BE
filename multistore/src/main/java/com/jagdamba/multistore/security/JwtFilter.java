package com.jagdamba.multistore.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

/**
 * JwtFilter - validates JWT from Authorization header and sets authentication.
 *
 * Expected behavior:
 * - If request path matches EXCLUDE_URLS -> filter is skipped.
 * - If Authorization header is present:
 *     - If token valid -> set SecurityContext and request attributes.
 *     - If token invalid/expired -> respond 401 and do NOT continue filter chain.
 * - If Authorization header is absent -> continue filter chain (security config should enforce access).
 */
@Component
public class JwtFilter extends OncePerRequestFilter {
    private static final Logger logger = LoggerFactory.getLogger(JwtFilter.class);

    private static final List<String> EXCLUDE_URLS = List.of(
            "/api/v1/auth/login",
            "/api/v1/auth/register",
            "/h2-console/**",
            "/swagger-ui/**",
            "/api/v1/users/**",
            "/api/v1/stores/**",
            "/v3/api-docs/**",
            "/swagger-resources/**",
            "/swagger-ui.html"
    );

    private final AntPathMatcher pathMatcher = new AntPathMatcher();
    private final JwtUtil jwtUtil;

    public JwtFilter(JwtUtil jwtUtil) {
        this.jwtUtil = Objects.requireNonNull(jwtUtil, "jwtUtil");
    }

    /**
     * Skip filter for configured public endpoints and OPTIONS preflight.
     */
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        String path = request.getRequestURI(); // includes context path
        // skip if any configured pattern matches
        for (String pattern : EXCLUDE_URLS) {
            if (pathMatcher.match(pattern, path)) {
                return true;
            }
        }
        // skip preflight
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }
        return false;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        // If no Authorization header — just continue (security will enforce access if required)
        if (authHeader == null || authHeader.isBlank()) {
            filterChain.doFilter(request, response);
            return;
        }

        if (!authHeader.startsWith("Bearer ")) {
            // malformed header - treat as invalid token
            logger.warn("Authorization header present but does not start with 'Bearer ': {}", authHeader);
            sendUnauthorized(response, "invalid_authorization_header", "Authorization header must start with 'Bearer '");
            return;
        }

        String token = authHeader.substring(7).trim();
        if (token.isBlank()) {
            sendUnauthorized(response, "empty_token", "Bearer token is empty");
            return;
        }

        try {
            // Expecting JwtUtil.validate to return Jws<Claims>
            Jws<Claims> jws = jwtUtil.validate(token);
            Claims claims = jws.getBody();

            Long userId = claims.get("userId") == null ? null
                    : Long.valueOf(claims.get("userId").toString());
            Long storeId = claims.get("storeId") == null ? null
                    : Long.valueOf(claims.get("storeId").toString());
            String role = claims.get("role") == null ? null : claims.get("role").toString();

            List<SimpleGrantedAuthority> authorities = (role != null && !role.isBlank())
                    ? List.of(new SimpleGrantedAuthority(role))
                    : Collections.emptyList();

            // Build a Spring Security User (fully-qualified to avoid collisions with your entity.User)
            UserDetails principal = org.springframework.security.core.userdetails.User
                    .withUsername(claims.getSubject() != null ? claims.getSubject() : "unknown")
                    .password("") // no password in token
                    .authorities(authorities)
                    .accountExpired(false)
                    .accountLocked(false)
                    .credentialsExpired(false)
                    .disabled(false)
                    .build();

            UsernamePasswordAuthenticationToken authToken =
                    new UsernamePasswordAuthenticationToken(principal, null, principal.getAuthorities());
            SecurityContextHolder.getContext().setAuthentication(authToken);

            // expose useful attributes to controllers/services
            request.setAttribute("userId", userId);
            request.setAttribute("storeId", storeId);
            request.setAttribute("role", role);

            // continue
            filterChain.doFilter(request, response);

        } catch (io.jsonwebtoken.ExpiredJwtException e) {
            logger.warn("JWT expired for request {}: {}", request.getRequestURI(), e.getMessage());
            sendUnauthorized(response, "token_expired", "Token is expired");
        } catch (io.jsonwebtoken.JwtException e) {
            logger.warn("Invalid JWT for request {}: {}", request.getRequestURI(), e.getMessage());
            sendUnauthorized(response, "invalid_token", "Token is invalid");
        } catch (Exception e) {
            logger.error("Unexpected error while processing JWT for request " + request.getRequestURI(), e);
            sendUnauthorized(response, "jwt_processing_error", "Unexpected error processing token");
        }
    }

    private void sendUnauthorized(HttpServletResponse response, String errorCode, String message) throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");
        String json = String.format("{\"error\":\"%s\",\"message\":\"%s\"}", escapeJson(errorCode), escapeJson(message));
        response.getOutputStream().write(json.getBytes(StandardCharsets.UTF_8));
    }

    // minimal JSON string escaper for messages (keeps it safe)
    private static String escapeJson(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "\\r");
    }
}