package com.example.demo.service;

import com.example.demo.dto.DocumentUploadResponse;
import com.example.demo.storage.FileStorageService;
import com.example.demo.validator.FileValidator;
import com.example.demo.extraction.PdfExtractionService;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@Service
public class DocumentService {

    private final FileStorageService fileStorageService;
    private final FileValidator fileValidator;
    private final PdfExtractionService pdfExtractionService;

    public DocumentService(
            FileStorageService fileStorageService,
            FileValidator fileValidator,
            PdfExtractionService pdfExtractionService) {

        this.fileStorageService = fileStorageService;
        this.fileValidator = fileValidator;
        this.pdfExtractionService = pdfExtractionService;
    }

    public DocumentUploadResponse uploadDocument(MultipartFile file) {

        fileValidator.validate(file);

        String documentId = UUID.randomUUID().toString();

        String extractedText = pdfExtractionService.extractText(file);

        String storageKey = fileStorageService.upload(file, "documents");

        return new DocumentUploadResponse(
                documentId,
                file.getOriginalFilename(),
                file.getContentType(),
                file.getSize(),
                "Document saved successfully",
                extractedText
        );
    }
}