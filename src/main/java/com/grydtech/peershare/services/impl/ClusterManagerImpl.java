package com.grydtech.peershare.services.impl;

import com.grydtech.peershare.models.Node;
import com.grydtech.peershare.services.ClusterManager;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Service
public class ClusterManagerImpl implements ClusterManager {

    private Map<String, Node> nodeMap = new HashMap<>();

    @Override
    public Collection<Node> getNodes() {
        return nodeMap.values();
    }

    @Override
    public void addNode(Node node) {
        nodeMap.put(node.getId(), node);
    }

    @Override
    public void removeNode(Node node) {
        nodeMap.remove(node.getId());
    }
}
