package com.grydtech.peershare.filemanagement.models;

public class FileInfo {

    private Integer fileId;
    private String fileName;
    private String hashCode;
    private String fileUrl;

    public FileInfo(Integer fileId, String fileName, String hashCode, String fileUrl) {
        this.fileId = fileId;
        this.fileName = fileName;
        this.hashCode = hashCode;
        this.fileUrl = fileUrl;
    }

    public Integer getFileId() {
        return fileId;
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
