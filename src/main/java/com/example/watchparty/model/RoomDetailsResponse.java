
package com.example.watchparty.model;

import com.example.watchparty.enums.Role;

import java.util.List;

public class RoomDetailsResponse {

    private String roomId;
    private String hostName;
    private List<ParticipantInfo> participants;

    public RoomDetailsResponse(String roomId, String hostName,
                               List<ParticipantInfo> participants) {
        this.roomId = roomId;
        this.hostName = hostName;
        this.participants = participants;
    }

    public String getRoomId() {
        return roomId;
    }

    public String getHostName() {
        return hostName;
    }

    public List<ParticipantInfo> getParticipants() {
        return participants;
    }

    public static class ParticipantInfo {

        private String participantId;
        private String username;
        private Role role;

        public ParticipantInfo(String participantId, String username,
                               Role role) {
            this.participantId = participantId;
            this.username = username;
            this.role = role;
        }

        public String getParticipantId() {
            return participantId;
        }

        public String getUsername() {
            return username;
        }

        public Role getRole() {
            return role;
        }
    }
}
