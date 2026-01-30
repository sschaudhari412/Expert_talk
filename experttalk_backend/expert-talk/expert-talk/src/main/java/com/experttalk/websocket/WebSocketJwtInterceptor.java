package com.experttalk.websocket;

import java.util.List;

import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.security.core.context.SecurityContextHolder;


import com.experttalk.security.CustomUserDetailsService;
import com.experttalk.security.JwtUtil;

@Component
public class WebSocketJwtInterceptor implements ChannelInterceptor {

    private final JwtUtil jwtUtil;
    private final CustomUserDetailsService userDetailsService;

    public WebSocketJwtInterceptor(
            JwtUtil jwtUtil,
            CustomUserDetailsService userDetailsService) {
        this.jwtUtil = jwtUtil;
        this.userDetailsService = userDetailsService;
    }

    @Override
    public Message<?> preSend(Message<?> message, MessageChannel channel) {

        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(message);

        try {
            if (StompCommand.CONNECT.equals(accessor.getCommand())) {
                System.out.println("WebSocket CONNECT attempt received");

                List<String> authHeaders =
                        accessor.getNativeHeader("Authorization");

                if (authHeaders == null || authHeaders.isEmpty()) {
                    System.out.println("ERROR: Missing Authorization header");
                    throw new RuntimeException("Missing Authorization header");
                }

                String bearerToken = authHeaders.get(0);
                System.out.println("Received token: " + bearerToken.substring(0, 20) + "...");

                if (!bearerToken.startsWith("Bearer ")) {
                    System.out.println("ERROR: Invalid Authorization header format");
                    throw new RuntimeException("Invalid Authorization header");
                }

                String token = bearerToken.substring(7);
                
                // Validate token before extracting claims
                if (!jwtUtil.validateToken(token)) {
                    System.out.println("ERROR: Invalid or expired JWT token");
                    throw new RuntimeException("Invalid or expired JWT token");
                }
                
                String email = jwtUtil.extractEmail(token);
                System.out.println("Authenticated user: " + email);

                UserDetails userDetails =
                        userDetailsService.loadUserByUsername(email);

                Authentication authentication =
                        new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,
                                userDetails.getAuthorities()
                        );

                // Set user for this session
                accessor.setUser(authentication);
                
                // Store authentication in session attributes for MESSAGE frames
                accessor.getSessionAttributes().put("authentication", authentication);
                
                System.out.println("WebSocket authentication successful for: " + email);
            } else if (StompCommand.MESSAGE.equals(accessor.getCommand())) {
                // For MESSAGE frames, restore the user from session attributes
                Authentication auth = (Authentication) accessor.getSessionAttributes().get("authentication");
                if (auth != null) {
                    accessor.setUser(auth);
                    System.out.println("Restored user for MESSAGE: " + auth.getName());
                }
            }
        } catch (Exception e) {
            System.out.println("WebSocket authentication failed: " + e.getMessage());
            e.printStackTrace();
            throw e;
        } finally {
            // Required to avoid thread leaks
            SecurityContextHolder.clearContext();
        }

        return message;
    }


}
