package com.grydtech.peershare.ui.models;

public class SearchResult {

    private String fileName;
    private String hashCode;
    private String fileUrl;

    public SearchResult(String fileName, String hashCode, String fileUrl) {
        this.fileName = fileName;
        this.hashCode = hashCode;
        this.fileUrl = fileUrl;
    }

    public String getFileName() {
        return fileName;
    }

    public String getHashCode() {
        return hashCode;
    }

    public String getFileUrl() {
        return fileUrl;
    }
}
