package com.example.demo.dto;

public record DocumentUploadResponse(
        String documentId,
        String fileName,
        String contentType,
        long fileSize,
        String message,
          String extractedText
) {
}