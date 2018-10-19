package com.grydtech.peershare.services;

public interface UDPSender {
    void send(String host, int port, String message);
}
