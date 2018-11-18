package com.grydtech.peershare.peermanagement.models;

public interface DeserializableMessage {
    void deserialize(String message) throws Exception;
}
