package org.code.service;

import org.code.model.User;
import org.code.model.ChatMessage;
import org.code.model.Room;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class RoomManager {
    private static final Logger LOGGER = LoggerFactory.getLogger(RoomManager.class);
    private static final RoomManager INSTANCE = new RoomManager();

    private final Map<String, Room> rooms = new ConcurrentHashMap<>();

    private RoomManager() {}

    public static RoomManager getInstance() {
        return INSTANCE;
    }

    public Room getOrCreateRoom(String roomId) {
        return rooms.computeIfAbsent(roomId, id -> {
            LOGGER.info("Creating new room: {}", id);
            return new Room();
        });
    }

    public Room getRoom(String roomId) {
        return rooms.get(roomId);
    }

    public void addUserToRoom(String roomId, User user) {
        Room room = getOrCreateRoom(roomId);
        room.addUser(user);
        LOGGER.info("User {} joined room {}", user.getUsername(), roomId);
    }

    public void removeUserFromRoom(String roomId, String userId) {
        Room room = rooms.get(roomId);
        if (room != null) {
            room.removeUser(userId);
            LOGGER.info("User {} left room {}", userId, roomId);

            if (room.isEmpty()) {
                rooms.remove(roomId);
                LOGGER.info("Room {} removed (empty)", roomId);
            }
        }
    }

    public void addMessageToRoom(String roomId, ChatMessage message) {
        Room room = getOrCreateRoom(roomId);
        room.addMessage(message);
        LOGGER.debug("Message added to room {}", roomId);
    }

    public void updateRoomCode(String roomId, String code) {
        Room room = getOrCreateRoom(roomId);
        room.setCode(code);
        LOGGER.debug("Code updated in room {}", roomId);
    }

    public String findRoomByUserId(String userId) {
        for (Map.Entry<String, Room> entry : rooms.entrySet()) {
            if (entry.getValue().getUsers().stream()
                    .anyMatch(user -> user.getId().equals(userId))) {
                return entry.getKey();
            }
        }
        return null;
    }
}