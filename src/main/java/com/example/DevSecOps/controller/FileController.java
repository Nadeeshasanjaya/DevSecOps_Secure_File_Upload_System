package com.example.DevSecOps.controller;

import com.example.DevSecOps.entity.FileEntity;
import com.example.DevSecOps.service.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/files")
@CrossOrigin
public class FileController {

    @Autowired
    private FileService fileService;

    @PostMapping("/upload")
    public FileEntity uploadFile(@RequestParam("file") MultipartFile file, @RequestParam("username") String username) throws IOException {
        return fileService.uploadFile(file, username);
    }

    @GetMapping("/all")
    public List<FileEntity> getAllFiles() {
        return fileService.getAllFiles();
    }

    @DeleteMapping("/{id}")
    public void deleteFile(@PathVariable Long id) throws IOException {
        fileService.deleteFile(id);
    }
}
