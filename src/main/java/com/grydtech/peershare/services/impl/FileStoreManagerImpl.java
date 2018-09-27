package com.grydtech.peershare.services.impl;

import com.grydtech.peershare.services.FileStoreManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.*;

@Service
public class FileStoreManagerImpl implements FileStoreManager {

    private static final Logger LOGGER = LoggerFactory.getLogger(FileStoreManagerImpl.class);

    private static Map<String, String> fileIndex = new HashMap<>();

    @Override
    public void index(String basePath) {
        LOGGER.info("=================================================================");

        List<File> directories = new ArrayList<>();
        directories.add(new File(basePath));

        while (!directories.isEmpty()) {
            File directory = directories.get(0);
            LOGGER.info("indexing started in \"{}\"", directory.getPath());
            for (final File entry : Objects.requireNonNull(directory.listFiles())) {
                if (entry.isDirectory()) {
                    directories.add(entry);
                } else {
                    add(entry.getName(), entry.getPath());
                }
            }
            directories.remove(0);
        }

        LOGGER.info("indexing completed");
        LOGGER.info("=================================================================");
    }

    @Override
    public void add(String fileName, String filePath) {
        fileIndex.put(fileName, filePath);
        LOGGER.info("file \"{}\" added to index", fileName);
    }

    @Override
    public void remove(String fileName) {
        fileIndex.remove(fileName);
        LOGGER.info("file \"{}\" removed from index", fileName);
    }

    @Override
    public boolean has(String fileName) {
        return fileIndex.containsKey(fileName);
    }

    @Override
    public String get(String fileName) {
        return fileIndex.get(fileName);
    }
}
