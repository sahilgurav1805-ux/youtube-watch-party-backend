
package com.example.watchparty.model;

import com.example.watchparty.enums.Role;

public class RoomSessionResponse {

    private String roomId;
    private String participantId;
    private String username;
    private String token;
    private Role role;

    public RoomSessionResponse(
            String roomId,
            String participantId,
            String username,
            String token,
            Role role
    ) {
        this.roomId = roomId;
        this.participantId = participantId;
        this.username = username;
        this.token = token;
        this.role = role;
    }

    public String getRoomId() {
        return roomId;
    }

    public String getParticipantId() {
        return participantId;
    }

    public String getUsername() {
        return username;
    }

    public String getToken() {
        return token;
    }

    public Role getRole() {
        return role;
    }
}
