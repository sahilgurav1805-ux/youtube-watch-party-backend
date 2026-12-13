
package com.example.watchparty.controller;

import com.example.watchparty.model.ChatMessage;
import com.example.watchparty.repository.ChatMessageRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
@CrossOrigin(origins = {
        "http://localhost:5173",
        "https://youtube-watch-party-ecru.vercel.app"
})
public class ChatHistoryController {

    private final ChatMessageRepository chatMessageRepository;

    public ChatHistoryController(
            ChatMessageRepository chatMessageRepository
    ) {
        this.chatMessageRepository = chatMessageRepository;
    }

    @GetMapping("/{roomId}/chat")
    public List<ChatMessage> getChatHistory(
            @PathVariable String roomId
    ) {
        return chatMessageRepository
                .findByRoomIdOrderByTimestampAsc(roomId);
    }
}
