package org.example.librarymanagement.config;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

    @MessageMapping("/chat.send") // maps /app/chat.send
    @SendTo("/topic/public")      // broadcast to /topic/public
    public ChatMessage sendMessage(ChatMessage message) {
        return message; // can also save to DB here
    }
}