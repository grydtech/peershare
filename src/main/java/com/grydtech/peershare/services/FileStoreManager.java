package com.grydtech.peershare.services;

import org.springframework.stereotype.Service;

public interface FileStoreManager {
    void index(String basePath);
    void add(String fileName, String filePath);
    void remove(String fileName);
    boolean has(String fileName);
    String get(String fileName);
}
