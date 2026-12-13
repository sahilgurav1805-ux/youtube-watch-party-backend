
package com.example.watchparty.config;

import com.example.watchparty.model.Participant;
import com.example.watchparty.service.RoomService;

import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.MessagingException;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.stereotype.Component;

import java.security.Principal;
import java.util.Map;

@Component
public class WebSocketAuthInterceptor implements ChannelInterceptor {

    private final RoomService roomService;

    public WebSocketAuthInterceptor(RoomService roomService) {
        this.roomService = roomService;
    }

    @Override
    public Message<?> preSend(
            Message<?> message,
            MessageChannel channel
    ) {

        StompHeaderAccessor accessor =
                MessageHeaderAccessor.getAccessor(
                        message,
                        StompHeaderAccessor.class
                );

        if (accessor == null) {
            return message;
        }

        if (StompCommand.CONNECT.equals(accessor.getCommand())) {

            String roomId =
                    accessor.getFirstNativeHeader("roomId");

            String token =
                    accessor.getFirstNativeHeader("token");

            if (roomId == null || token == null) {
                throw new MessagingException(
                        "Room ID and token are required!"
                );
            }

            Participant participant =
                    roomService.authenticateParticipant(roomId, token);

            Map<String, Object> sessionAttributes =
                    accessor.getSessionAttributes();

            if (sessionAttributes == null) {
                throw new MessagingException(
                        "WebSocket session unavailable!"
                );
            }

            sessionAttributes.put("roomId", roomId);
            sessionAttributes.put(
                    "participantId",
                    participant.getParticipantId()
            );

            Principal principal =
                    () -> participant.getParticipantId();

            accessor.setUser(principal);
        }

        return message;
    }
}
