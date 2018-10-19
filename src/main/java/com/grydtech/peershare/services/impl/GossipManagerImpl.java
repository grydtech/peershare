package com.grydtech.peershare.services.impl;

import com.grydtech.peershare.models.GossipMessage;
import com.grydtech.peershare.services.ClusterManager;
import com.grydtech.peershare.services.GossipManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GossipManagerImpl implements GossipManager {

    private final ClusterManager clusterManager;

    @Autowired
    public GossipManagerImpl(ClusterManager clusterManager) {
        this.clusterManager = clusterManager;
    }

    @Override
    public void sendGossip(GossipMessage message) {

    }

    @Override
    public void handleGossip(GossipMessage message) {

    }
}
