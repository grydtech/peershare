package com.grydtech.peershare.filemanagement.models;

public class FileInfo {

    private Integer id;
    private String name;
    private String hash;
    private String path;

    public FileInfo(Integer id, String name, String hash, String path) {
        this.id = id;
        this.name = name;
        this.hash = hash;
        this.path = path;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getHash() {
        return hash;
    }

    public String getPath() {
        return path;
    }
}
