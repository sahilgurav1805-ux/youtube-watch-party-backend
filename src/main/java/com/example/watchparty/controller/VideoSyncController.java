
package com.example.watchparty.controller;

import com.example.watchparty.model.VideoState;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Controller
public class VideoSyncController {

    private final SimpMessagingTemplate messageTemplate;

    // Stores the latest video state for each room
    private final Map<String, VideoState> roomVideoStates =
            new ConcurrentHashMap<>();

    public VideoSyncController(SimpMessagingTemplate messageTemplate) {
        this.messageTemplate = messageTemplate;
    }

    @MessageMapping("/room/{roomId}/video")
    public void syncVideo(
            @DestinationVariable String roomId,
            VideoState videoState
    ) {
        // Save the latest video state
        roomVideoStates.put(roomId, videoState);

        // Broadcast to everyone in the room
        messageTemplate.convertAndSend(
                "/topic/room/" + roomId + "/video",
                videoState
        );
    }

    // Retrieve the latest video state for a room
    public VideoState getLatestVideoState(String roomId) {
        return roomVideoStates.get(roomId);
    }
}
