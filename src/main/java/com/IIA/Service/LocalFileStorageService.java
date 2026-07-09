package com.IIA.Service;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.PostConstruct;

//import javax.annotation.PostConstruct;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

//@Service
//public class LocalFileStorageService {
//
//    private final Path root = Paths.get("uploads");
//
//    @PostConstruct
//    public void init() throws IOException {
//        if (!Files.exists(root)) {
//            Files.createDirectories(root);
//        }
//    }
//    public void deleteFile(String filePath) throws IOException {
//        if (filePath == null || filePath.isEmpty()) {
//            return ;
//        }
//
//    
//    public String storeFile(MultipartFile file) {
//        String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
//        try {
//            Files.copy(file.getInputStream(), root.resolve(filename));
//            return "/uploads/" + filename;
//        } catch (IOException e) {
//            throw new RuntimeException("Failed to store file", e);
//        }
//    }
//}
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class LocalFileStorageService {

    private final Path root = Paths.get("uploads");

    @PostConstruct
    public void init() throws IOException {
        if (!Files.exists(root)) {
            Files.createDirectories(root);
        }
    }

    public void deleteFile(String filePath) throws IOException {
        if (filePath == null || filePath.isEmpty()) {
            return;
        }
        
        Path fileToDelete = root.resolve(filePath.replaceFirst("/uploads/", "")).normalize();
        
        // Security check to prevent directory traversal
        if (!fileToDelete.startsWith(root)) {
            throw new SecurityException("Cannot delete file outside upload directory");
        }
        
        Files.deleteIfExists(fileToDelete);
    }

    public String storeFile(MultipartFile file) {
        String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
        try {
            Files.copy(file.getInputStream(), root.resolve(filename));
            return "/uploads/" + filename;
        } catch (IOException e) {
            throw new RuntimeException("Failed to store file", e);
        }
    }
}

