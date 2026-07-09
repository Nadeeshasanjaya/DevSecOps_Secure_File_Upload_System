package com.example.DevSecOps.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.DevSecOps.exception.FileValidationException;

import java.util.Arrays;
import java.util.List;

@Service
public class FileValidationService {


    private final List<String> allowedExtensions =
            Arrays.asList(
                    "txt",
                    "pdf",
                    "jpg",
                    "jpeg",
                    "png",
                    "docx"
            );


    private final long MAX_FILE_SIZE = 10 * 1024 * 1024; // 10MB


    public void validateFile(MultipartFile file) {


        // Check empty file
        if(file.isEmpty()){
            throw new FileValidationException("File is empty");
        }


        // Check size
        if(file.getSize() > MAX_FILE_SIZE){
            throw new FileValidationException(
                    "File size exceeds 10MB"
            );
        }


        // Check filename
        String filename = file.getOriginalFilename();


        if(filename == null || !filename.contains(".")){
            throw new FileValidationException(
                    "Invalid filename"
            );
        }


        // Get extension
        String extension =
                filename.substring(filename.lastIndexOf(".") + 1)
                        .toLowerCase();


        // Check allowed extensions
        if(!allowedExtensions.contains(extension)){
            throw new FileValidationException(
                    "File type not allowed: " + extension
            );
        }

    }

}