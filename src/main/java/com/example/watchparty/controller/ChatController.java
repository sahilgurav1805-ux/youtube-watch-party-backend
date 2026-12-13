
package com.example.watchparty.controller;

import com.example.watchparty.model.ChatMessage;
import com.example.watchparty.repository.ChatMessageRepository;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

    private final SimpMessagingTemplate messagingTemplate;
    private final ChatMessageRepository chatMessageRepository;

    public ChatController(
            SimpMessagingTemplate messagingTemplate,
            ChatMessageRepository chatMessageRepository
    ) {
        this.messagingTemplate = messagingTemplate;
        this.chatMessageRepository = chatMessageRepository;
    }

    @MessageMapping("/room/{roomId}/chat")
    public void sendMessage(
            @DestinationVariable String roomId,
            ChatMessage chatMessage
    ) {
        chatMessage.setRoomId(roomId);

        if (chatMessage.getTimestamp() == null) {
            chatMessage.setTimestamp(java.time.Instant.now());
        }

        // Save message in MongoDB
        ChatMessage savedMessage =
                chatMessageRepository.save(chatMessage);

        // Broadcast saved message to room participants
        messagingTemplate.convertAndSend(
                "/topic/room/" + roomId + "/chat",
                savedMessage
        );
    }
}
