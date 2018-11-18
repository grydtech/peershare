package com.grydtech.peershare.peermanagement.models.servermessages;

import com.grydtech.peershare.peermanagement.models.SerializableMessage;

public class RegisterRequestMessage implements SerializableMessage {
    private final String host;
    private final Integer port;
    private final String username;

    public RegisterRequestMessage(String host, Integer port, String username) {
        this.host = host;
        this.port = port;
        this.username = username;
    }

    public String getHost() {
        return host;
    }

    public Integer getPort() {
        return port;
    }

    public String getUsername() {
        return username;
    }

    @Override
    public String serialize() {
        String s = String.format("REG %s %s %s", host, port, username);
        return String.format("%04d %s", s.length(), s);
    }
}
