package com.grydtech.peershare.ui.models;

public class SearchResult {

    private String fileName;
    private String fileHash;
    private String fileUrl;

    public SearchResult(String fileName, String fileHash, String fileUrl) {
        this.fileName = fileName;
        this.fileHash = fileHash;
        this.fileUrl = fileUrl;
    }

    public String getFileName() {
        return fileName;
    }

    public String getFileHash() {
        return fileHash;
    }

    public String getFileUrl() {
        return fileUrl;
    }
}
