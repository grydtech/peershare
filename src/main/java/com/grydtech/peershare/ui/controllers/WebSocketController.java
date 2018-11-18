package com.grydtech.peershare.ui.controllers;

import com.grydtech.peershare.ui.models.SearchRequest;
import com.grydtech.peershare.ui.models.SearchResponse;
import com.grydtech.peershare.ui.models.SearchResult;
import com.grydtech.peershare.filemanagement.services.FileStoreManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class WebSocketController {

    private static final Logger LOGGER = LoggerFactory.getLogger(WebSocketController.class);

    private final FileStoreManager fileStoreManager;
    private final SimpMessagingTemplate template;

    @Autowired
    public WebSocketController(FileStoreManager fileStoreManager, SimpMessagingTemplate template) {
        this.fileStoreManager = fileStoreManager;
        this.template = template;
    }

    @MessageMapping("/search")
    public void search(SearchRequest searchRequest) {
        LOGGER.info("file search request received searchText: \"{}\"", searchRequest.getSearchText());

        fileStoreManager.search(searchRequest.getSearchText()).forEach(f -> {
            SearchResponse searchResponse = new SearchResponse(searchRequest.getSearchId(),
                    new SearchResult(f.getFileName(), f.getHashCode(), "http://localhost:8080/files/" + f.getFileId()));
            this.template.convertAndSend("/topic/results", searchResponse);
        });
    }
}
