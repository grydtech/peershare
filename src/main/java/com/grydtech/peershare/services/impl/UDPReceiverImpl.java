package com.grydtech.peershare.services.impl;

import com.grydtech.peershare.services.UDPReceiver;

import java.net.DatagramSocket;
import java.net.SocketException;

public class UDPReceiverImpl implements UDPReceiver {
    @Override
    public void listen() {
        new Thread(() -> {
            try {
                DatagramSocket datagramSocket = new DatagramSocket(30000);
            } catch (SocketException e) {
                e.printStackTrace();
            }
        }).start();
    }
}
