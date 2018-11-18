package com.grydtech.peershare.ui.controllers;

import com.grydtech.peershare.filemanagement.models.FileInfo;
import com.grydtech.peershare.filemanagement.services.FileStoreManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

@Controller
public class HttpController {

    private static final Logger LOGGER = LoggerFactory.getLogger(HttpController.class);

    private final FileStoreManager fileStoreManager;

    @Autowired
    public HttpController(FileStoreManager fileStoreManager) {
        this.fileStoreManager = fileStoreManager;
    }

    @GetMapping("files/{id}")
    public ResponseEntity<InputStreamResource> getFile(@PathVariable Integer id) throws FileNotFoundException {
        LOGGER.info("file download request received for fileId: \"{}\"", id);

        FileInfo fileInfo = fileStoreManager.get(id);
        File file = new File(fileInfo.getFileUrl());
        InputStreamResource inputStreamResource = new InputStreamResource(new FileInputStream(file));

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_OCTET_STREAM_VALUE)
                .contentLength(file.length())
                .body(inputStreamResource);
    }
}
