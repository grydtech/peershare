package com.grydtech.peershare.filemanagement.services.impl;

import com.grydtech.peershare.filemanagement.models.FileInfo;
import com.grydtech.peershare.filemanagement.services.FileStoreManager;
import org.apache.commons.codec.digest.DigestUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.*;
import java.util.*;

@Service
public class FileStoreManagerImpl implements FileStoreManager {

    private static final Logger LOGGER = LoggerFactory.getLogger(FileStoreManagerImpl.class);

    private static Map<Integer, FileInfo> fileIndex = new HashMap<>();

    @Override
    public void index(String basePath) {
        LOGGER.info("indexing started");
        LOGGER.info("=================================================================");

        List<File> directories = new ArrayList<>();
        directories.add(new File(basePath));

        int tempId = 1;

        while (!directories.isEmpty()) {
            File directory = directories.get(0);
            LOGGER.info("scanning \"{}\"", directory.getPath());
            for (final File entry : Objects.requireNonNull(directory.listFiles())) {
                if (entry.isDirectory()) {
                    directories.add(entry);
                } else {
                    String md5Hash = null;

                    try (InputStream is = new FileInputStream(entry)) {
                        md5Hash = DigestUtils.md5Hex(is);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }

                    add(tempId, new FileInfo(tempId, entry.getName(), md5Hash, entry.getAbsolutePath()));
                    tempId++;
                }
            }
            directories.remove(0);
        }

        LOGGER.info("indexing completed");
        LOGGER.info("=================================================================");
    }

    @Override
    public void add(Integer id, FileInfo fileInfo) {
        fileIndex.put(id, fileInfo);
        LOGGER.info("file: \"{}\" added to the index with fileId: \"{}\"", fileInfo.getName(), id);
    }

    @Override
    public void remove(Integer id) {
        fileIndex.remove(id);
        LOGGER.info("fileId: \"{}\" removed from the index", id);
    }

    @Override
    public List<FileInfo> search(String keyword) {
        List<FileInfo> files = new ArrayList<>();
        fileIndex.values().stream()
                .filter(f -> f.getName().toLowerCase().contains(keyword.toLowerCase()))
                .forEach(files::add);

        return files;
    }

    @Override
    public boolean has(Integer id) {
        return fileIndex.containsKey(id);
    }

    @Override
    public FileInfo get(Integer id) {
        return fileIndex.get(id);
    }
}
