package com.example.demo.service;

import com.example.demo.dto.DocumentUploadResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@Service
public class DocumentService {

    public DocumentUploadResponse uploadDocument(MultipartFile file) {

        String documentId = UUID.randomUUID().toString();

        return new DocumentUploadResponse(
                documentId,
                file.getOriginalFilename(),
                file.getContentType(),
                file.getSize(),
                "Document received successfully"
        );
    }
}