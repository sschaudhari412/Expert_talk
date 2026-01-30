package com.experttalk.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.experttalk.entity.ChatMessage;

public interface ChatMessageRepository
        extends JpaRepository<ChatMessage, Long> {

    List<ChatMessage> findBySessionIdOrderByTimestampAsc(Long sessionId);
}
