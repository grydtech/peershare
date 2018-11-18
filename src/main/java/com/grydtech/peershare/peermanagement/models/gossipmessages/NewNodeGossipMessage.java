package com.grydtech.peershare.peermanagement.models.gossipmessages;

import com.grydtech.peershare.peermanagement.models.GossipMessage;
import com.grydtech.peershare.peermanagement.models.Node;

public class NewNodeGossipMessage extends GossipMessage {
    private Node node;

    public NewNodeGossipMessage() {
    }

    public NewNodeGossipMessage(Node node) {
        this.node = node;
    }

    @Override
    public void deserialize(String message) {
        String[] parts = message.split(" ");

        if (!parts[1].equals("NEW_NODE")) return;

        node = new Node(parts[2], Integer.parseInt(parts[3]));
    }

    @Override
    public String serialize() {
        String s = String.format("NEW_NODE %s %s", node.getHost(), node.getPort());
        return String.format("%04d %s", s.length() + 5, s);
    }
}
