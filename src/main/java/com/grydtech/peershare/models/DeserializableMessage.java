package com.grydtech.peershare.models;

public interface DeserializableMessage {
    void deserialize(String message) throws Exception;
}
