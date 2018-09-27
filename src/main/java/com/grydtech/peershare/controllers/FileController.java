package com.grydtech.peershare.controllers;

import com.grydtech.peershare.services.FileStoreManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

@Controller
public class FileController {

    private final FileStoreManager fileStoreManager;

    @Autowired
    public FileController(FileStoreManager fileStoreManager) {
        this.fileStoreManager = fileStoreManager;
    }

    @GetMapping(value = "download")
    public ResponseEntity<InputStreamResource> downloadFile(@RequestParam(value = "file-name") String fileName) throws FileNotFoundException {
        String filePath = fileStoreManager.get(fileName);
        File file = new File(filePath);
        InputStreamResource inputStreamResource = new InputStreamResource(new FileInputStream(file));

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_OCTET_STREAM_VALUE)
                .contentLength(file.length())
                .body(inputStreamResource);
    }
}
