package com.grydtech.peershare.services;

import com.grydtech.peershare.models.GossipMessage;

public interface GossipManager {
    void sendGossip(GossipMessage message);
    void handleGossip(GossipMessage message);
}
