package org.code.websocket;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class UserUpdateMessage extends WebSocketMessage {
    @JsonProperty
    private List<String> users;

    public UserUpdateMessage() {
        super();
    }

    public UserUpdateMessage(String type, List<String> users) {
        super(type);
        this.users = users;
    }

    public List<String> getUsers() {
        return users;
    }

    public void setUsers(List<String> users) {
        this.users = users;
    }
}