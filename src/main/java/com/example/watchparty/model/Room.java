
package com.example.watchparty.model;

import com.example.watchparty.enums.Role;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "rooms")
public class Room {

    @Id
    private String roomId;

    private String hostName;

    private List<Participant> participants = new ArrayList<>();

    public Room() {
    }

    public Room(String roomId, String hostName, Participant host) {
        this.roomId = roomId;
        this.hostName = hostName;
        this.participants.add(host);
    }

    public String getRoomId() {
        return roomId;
    }

    public String getHostName() {
        return hostName;
    }

    public void setHostName(String hostName) {
        this.hostName = hostName;
    }

    public List<Participant> getParticipants() {
        return participants;
    }

    public void setParticipants(List<Participant> participants) {
        this.participants = participants;
    }

    public void addParticipant(Participant participant) {
        participants.add(participant);
    }

    public Participant findParticipant(String participantId) {
        return participants.stream()
                .filter(p -> p.getParticipantId().equals(participantId))
                .findFirst()
                .orElse(null);
    }

    public void removeParticipant(String participantId) {
        participants.removeIf(
                p -> p.getParticipantId().equals(participantId)
        );
    }

    public void updateParticipantRole(String participantId, Role role) {
        Participant participant = findParticipant(participantId);

        if (participant != null) {
            participant.setRole(role);
        }
    }
}
