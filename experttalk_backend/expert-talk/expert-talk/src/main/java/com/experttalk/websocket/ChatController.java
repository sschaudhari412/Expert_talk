package com.experttalk.websocket;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;

import java.security.Principal;

import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;

import com.experttalk.dto.ChatMessageRequest;
import com.experttalk.entity.Session;
import com.experttalk.entity.User;
import com.experttalk.service.ChatMessageService;
import com.experttalk.service.SessionService;
import com.experttalk.service.UserService;

@Controller
public class ChatController {

    private final SimpMessagingTemplate messagingTemplate;
    private final SessionService sessionService;
    private final UserService userService;
    private final ChatMessageService chatService;

    public ChatController(
            SimpMessagingTemplate messagingTemplate,
            SessionService sessionService,
            UserService userService,
            ChatMessageService chatService) {

        this.messagingTemplate = messagingTemplate;
        this.sessionService = sessionService;
        this.userService = userService;
        this.chatService = chatService;
    }

//    @MessageMapping("/chat.send")
//    public void send(
//            @Payload ChatMessageRequest request,
//            @Header("simpUser") Authentication auth // ✅ THIS IS THE FIX
//    ) {
//
//        if (auth == null) {
//            throw new RuntimeException("Unauthenticated WebSocket message");
//        }
//
//        User sender = userService.getByEmail(auth.getName());
//
//        Session session = sessionService.getSessionById(request.getSessionId());
//
//        // 🔐 Session validation
//        if (!sessionService.isSessionActive(session)) {
//            throw new RuntimeException("Session expired");
//        }
//
//        // 🔐 Access validation
//        if (!sender.getId().equals(session.getUser().getId())
//                && !sender.getId().equals(session.getExpert().getId())) {
//            throw new RuntimeException("Unauthorized chat access");
//        }
//
//        // 💾 Save message
//        chatService.saveMessage(
//                session.getId(),
//                sender.getId(),
//                sender.getRole().name(),
//                request.getMessage()
//        );
//
//        // 📢 Broadcast
//        messagingTemplate.convertAndSend(
//                "/topic/session/" + session.getId(),
//                request
//        );
//    }
    
    @MessageMapping("/chat.send")
    public void send(
            @Payload ChatMessageRequest request,
            SimpMessageHeaderAccessor headerAccessor) {

        // Validate input
        if (request == null || request.getSessionId() == null || 
            request.getMessage() == null || request.getMessage().trim().isEmpty()) {
            throw new RuntimeException("Invalid message request");
        }

        // Get authentication from session attributes
        Authentication authentication = (Authentication) headerAccessor.getSessionAttributes().get("authentication");
        
        if (authentication == null) {
            throw new RuntimeException("WebSocket authentication not found in session");
        }

        System.out.println("Processing message from: " + authentication.getName());
        
        User sender = userService.getByEmail(authentication.getName());

        Session session =
                sessionService.getSessionById(request.getSessionId());

        if (!sessionService.isSessionActive(session)) {
            throw new RuntimeException("Session expired");
        }

        if (!sender.getId().equals(session.getUser().getId())
                && !sender.getId().equals(session.getExpert().getId())) {
            throw new RuntimeException("Unauthorized");
        }

        chatService.saveMessage(
                session.getId(),
                sender.getId(),
                sender.getRole().name(),
                request.getMessage()
        );

        messagingTemplate.convertAndSend(
                "/topic/session/" + session.getId(),
                request
        );
    }

    
}
