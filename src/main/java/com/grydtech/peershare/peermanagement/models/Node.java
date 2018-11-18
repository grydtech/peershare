package com.grydtech.peershare.peermanagement.models;

public class Node {
    private String host;
    private Integer port;

    public Node(String host, Integer port) {
        this.host = host;
        this.port = port;
    }

    public String getId() {
        return host + ":" + port;
    }

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public Integer getPort() {
        return port;
    }

    public void setPort(Integer port) {
        this.port = port;
    }
}
