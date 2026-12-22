package com.example.demo.storage;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.beans.factory.annotation.Value;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;

@Service
public class LocalStorageService implements FileStorageService {

    @Value("${app.storage.upload-dir}")
    private String uploadDir;

    @Override
    public String upload(MultipartFile file, String folder) {

        try {

            Path directory = Paths.get(uploadDir, folder);

            Files.createDirectories(directory);

            String fileName = UUID.randomUUID().toString() + ".pdf";

            Path filePath = directory.resolve(fileName);

            try (InputStream inputStream = file.getInputStream()) {
                Files.copy(inputStream, filePath);
            }

            return folder + "/" + fileName;

        } catch (IOException e) {
            throw new RuntimeException("File upload failed", e);
        }
    }

    @Override
    public void delete(String fileKey) {
        throw new UnsupportedOperationException("Not implemented");
    }
}