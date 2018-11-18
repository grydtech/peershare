package com.grydtech.peershare.filemanagement.services;

import com.grydtech.peershare.filemanagement.models.FileInfo;

import java.util.List;

public interface FileStoreManager {
    void index(String basePath);
    void add(Integer id, FileInfo fileInfo);
    void remove(Integer id);
    List<FileInfo> search(String keyword);
    boolean has(Integer id);
    FileInfo get(Integer id);
}
