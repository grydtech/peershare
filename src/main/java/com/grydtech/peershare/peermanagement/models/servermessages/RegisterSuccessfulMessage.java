package com.grydtech.peershare.peermanagement.models.servermessages;

import com.grydtech.peershare.peermanagement.exceptions.AlreadyRegisteredException;
import com.grydtech.peershare.peermanagement.exceptions.BootstrapServerFullException;
import com.grydtech.peershare.peermanagement.exceptions.InvalidMessageException;
import com.grydtech.peershare.peermanagement.exceptions.RegisteredToAnotherUserException;
import com.grydtech.peershare.peermanagement.models.DeserializableMessage;
import com.grydtech.peershare.peermanagement.models.Node;

import java.util.ArrayList;
import java.util.List;

public class RegisterSuccessfulMessage implements DeserializableMessage {
    private List<Node> nodes;

    public RegisterSuccessfulMessage(List<Node> nodes) {
        this.nodes = nodes;
    }

    public List<Node> getNodes() {
        return nodes;
    }

    @Override
    public void deserialize(String message) throws Exception {
        String[] parts = message.split(" ");
        int count = Integer.parseInt(parts[2]);

        switch (count) {
            case 9999: throw new InvalidMessageException("failed, there is some error in the command");
            case 9998: throw new AlreadyRegisteredException("failed, already registered to you, unregister first");
            case 9997: throw new RegisteredToAnotherUserException("failed, registered to another user, try a different IP and port");
            case 9996: throw new BootstrapServerFullException("failed, can’t register. Bootstrap server full");
            default:
                nodes = new ArrayList<>();
                for (int i = 3; i < 3 + count * 2; i++) {
                    nodes.add(new Node(parts[i], Integer.parseInt(parts[i + 1])));
                }
        }
    }
}
