
package com.example.watchparty.model;

import com.example.watchparty.enums.Role;

public class Participant {

    private String participantId;
    private String username;
    private String token;
    private Role role;

    public Participant() {
    }

    public Participant(String participantId, String username,
                       String token, Role role) {
        this.participantId = participantId;
        this.username = username;
        this.token = token;
        this.role = role;
    }

    public String getParticipantId() {
        return participantId;
    }

    public void setParticipantId(String participantId) {
        this.participantId = participantId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
