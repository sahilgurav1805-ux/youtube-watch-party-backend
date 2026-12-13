
package com.example.watchparty.service;

import com.example.watchparty.enums.Role;
import com.example.watchparty.model.Participant;
import com.example.watchparty.model.Room;
import com.example.watchparty.model.RoomDetailsResponse;
import com.example.watchparty.model.RoomSessionResponse;
import com.example.watchparty.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class RoomService {

    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public RoomSessionResponse createRoom(String hostName) {

        String roomId;

        do {
            roomId = UUID.randomUUID()
                    .toString()
                    .substring(0, 6)
                    .toUpperCase();
        } while (roomRepository.existsById(roomId));

        Participant host = createParticipant(hostName, Role.HOST);

        Room room = new Room(roomId, hostName, host);

        roomRepository.save(room);

        return createSessionResponse(room, host);
    }

    public RoomSessionResponse joinRoom(
            String roomId,
            String username
    ) {

        Room room = roomRepository.findById(roomId)
                .orElseThrow(() ->
                        new RuntimeException("Room not found!"));

        Participant participant =
                createParticipant(username, Role.PARTICIPANT);

        room.addParticipant(participant);

        roomRepository.save(room);

        return createSessionResponse(room, participant);
    }

    private Participant createParticipant(
            String username,
            Role role
    ) {

        String participantId = UUID.randomUUID().toString();
        String token = UUID.randomUUID().toString()
                + UUID.randomUUID().toString();

        return new Participant(
                participantId,
                username,
                token,
                role
        );
    }

    private RoomSessionResponse createSessionResponse(
            Room room,
            Participant participant
    ) {

        return new RoomSessionResponse(
                room.getRoomId(),
                participant.getParticipantId(),
                participant.getUsername(),
                participant.getToken(),
                participant.getRole()
        );
    }

    public Room getRoom(String roomId) {

        return roomRepository.findById(roomId)
                .orElseThrow(() ->
                        new RuntimeException("Room not found!"));
    }

    public RoomDetailsResponse getRoomDetails(String roomId) {

        Room room = getRoom(roomId);

        var participants = room.getParticipants()
                .stream()
                .map(p -> new RoomDetailsResponse.ParticipantInfo(
                        p.getParticipantId(),
                        p.getUsername(),
                        p.getRole()
                ))
                .toList();

        return new RoomDetailsResponse(
                room.getRoomId(),
                room.getHostName(),
                participants
        );
    }


    public Participant authenticateParticipant(
            String roomId,
            String token
    ) {

        Room room = getRoom(roomId);

        return room.getParticipants()
                .stream()
                .filter(p -> p.getToken().equals(token))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("Invalid participant token!"));
    }


}
