package com.grydtech.peershare.services;

import com.grydtech.peershare.models.Node;

import java.util.Collection;

public interface ClusterManager {
    Collection<Node> getNodes();
    void addNode(Node node);
    void removeNode(Node node);
}
