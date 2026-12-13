
package com.example.watchparty.controller;

import com.example.watchparty.model.RoomSessionResponse;
import com.example.watchparty.model.RoomDetailsResponse;
import com.example.watchparty.model.VideoState;
import com.example.watchparty.service.RoomService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rooms")
@CrossOrigin(origins = {
        "http://localhost:5173",
        "https://youtube-watch-party-ecru.vercel.app"
})
public class RoomController {

    private final RoomService roomService;
    private final VideoSyncController videoSyncController;

    public RoomController(
            RoomService roomService,
            VideoSyncController videoSyncController
    ) {
        this.roomService = roomService;
        this.videoSyncController = videoSyncController;
    }

    @PostMapping("/create")
    public RoomSessionResponse createRoom(
            @RequestParam String hostName
    ) {
        return roomService.createRoom(hostName);
    }

    @GetMapping("/{roomId}")
    public RoomDetailsResponse getRoom(
            @PathVariable String roomId
    ) {
        return roomService.getRoomDetails(roomId);
    }

    @PostMapping("/{roomId}/join")
    public RoomSessionResponse joinRoom(
            @PathVariable String roomId,
            @RequestParam String username
    ) {
        return roomService.joinRoom(roomId, username);
    }

    @GetMapping("/{roomId}/video")
    public ResponseEntity<VideoState> getLatestVideo(
            @PathVariable String roomId
    ) {
        VideoState videoState =
                videoSyncController.getLatestVideoState(roomId);

        if (videoState == null) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(videoState);
    }
}
