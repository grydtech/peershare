package com.grydtech.peershare;

import com.grydtech.peershare.filemanagement.services.FileStoreManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

@SpringBootApplication
public class PeerShareApplication {

    @Value("${file-store.base}")
    private String fileStoreBase;

    private final FileStoreManager fileStoreManager;

    @Autowired
    public PeerShareApplication(FileStoreManager fileStoreManager) {
        this.fileStoreManager = fileStoreManager;
    }

    @EventListener
    public void afterApplicationReady(ApplicationReadyEvent event) {
        this.fileStoreManager.index(this.fileStoreBase);
    }

    public static void main(String[] args) {
        SpringApplication.run(PeerShareApplication.class);
    }
}
