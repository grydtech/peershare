package com.grydtech.peershare.peermanagement.models.gossipmessages;

import com.grydtech.peershare.peermanagement.models.GossipMessage;
import com.grydtech.peershare.peermanagement.models.Node;

public class FailedNodeGossipMessage extends GossipMessage {
    private Node node;
    private Integer remainingRetries;

    public FailedNodeGossipMessage() {
    }

    public FailedNodeGossipMessage(Node node, Integer remainingRetries) {
        this.node = node;
        this.remainingRetries = remainingRetries;
    }

    public Node getNode() {
        return node;
    }

    public Integer getRemainingRetries() {
        return remainingRetries;
    }

    public void setRemainingRetries(Integer remainingRetries) {
        this.remainingRetries = remainingRetries;
    }

    @Override
    public void deserialize(String message) {
        String[] parts = message.split(" ");

        if (!parts[1].equals("FAILED_NODE")) return;

        node = new Node(parts[2], Integer.parseInt(parts[3]));
        remainingRetries = Integer.parseInt(parts[4]);
    }

    @Override
    public String serialize() {
        String s = String.format("FAILED_NODE %s %s %s", node.getHost(), node.getPort(), remainingRetries);
        return String.format("%04d %s", s.length() + 5, s);
    }
}
