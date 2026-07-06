package com.example.DevSecOps.service;

import com.example.DevSecOps.entity.FileEntity;
import com.example.DevSecOps.repository.FileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class FileService {

    private final String FOLDER_PATH = "uploads/";

    @Autowired
    private FileRepository fileRepository;

    public FileEntity uploadFile(MultipartFile file, String username) throws IOException {

        String storedName = UUID.randomUUID() + "_" + file.getOriginalFilename();

        File uploadDir = new File(FOLDER_PATH);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        file.transferTo(new File(FOLDER_PATH + storedName));

        FileEntity f = new FileEntity();
        f.setOriginalFileName(file.getOriginalFilename());
        f.setStoredFileName(storedName);
        f.setFileType(file.getContentType());
        f.setFileSize(file.getSize());
        f.setScanStatus("SAFE");
        f.setUploadDate(LocalDateTime.now());
        f.setUploadedBy(username);

        return fileRepository.save(f);
    }

    public List<FileEntity> getAllFiles() {
        return fileRepository.findAll();
    }

    public void deleteFile(Long id) {
        fileRepository.deleteById(id);
    }
}