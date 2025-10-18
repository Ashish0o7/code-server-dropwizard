package org.code.model;

import org.code.model.ChatMessage;
import org.code.model.User;

import java.util.ArrayList;
import java.util.List;

public class Room {
    private final List<User> users;
    private final List<ChatMessage> messages;
    private String code;

    public Room() {
        this.users = new ArrayList<>();
        this.messages = new ArrayList<>();
        this.code = "//new code is added";
    }

    public synchronized List<User> getUsers() {
        return new ArrayList<>(users);
    }

    public synchronized void addUser(User user) {
        users.add(user);
    }

    public synchronized void removeUser(String userId) {
        users.removeIf(user -> user.getId().equals(userId));
    }

    public synchronized List<ChatMessage> getMessages() {
        return new ArrayList<>(messages);
    }

    public synchronized void addMessage(ChatMessage message) {
        messages.add(message);
    }

    public synchronized String getCode() {
        return code;
    }

    public synchronized void setCode(String code) {
        this.code = code;
    }

    public synchronized boolean isEmpty() {
        return users.isEmpty();
    }
}