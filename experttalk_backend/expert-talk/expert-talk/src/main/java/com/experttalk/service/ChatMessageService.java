package com.experttalk.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.experttalk.entity.ChatMessage;
import com.experttalk.repository.ChatMessageRepository;

@Service
public class ChatMessageService {

    private final ChatMessageRepository repository;

    public ChatMessageService(ChatMessageRepository repository) {
        this.repository = repository;
    }

    public ChatMessage saveMessage(
            Long sessionId,
            Long senderId,
            String senderRole,
            String content) {

        System.out.println("Saving message: sessionId=" + sessionId + ", senderId=" + senderId + ", content=" + content);
        
        ChatMessage msg = new ChatMessage();
        msg.setSessionId(sessionId);
        msg.setSenderId(senderId);
        msg.setSenderRole(senderRole);
        msg.setContent(content);
        msg.setTimestamp(LocalDateTime.now());

        ChatMessage saved = repository.save(msg);
        System.out.println("Message saved with ID: " + saved.getId());
        return saved;
    }
}
