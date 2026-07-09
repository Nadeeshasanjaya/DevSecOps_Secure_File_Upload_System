package com.example.DevSecOps.controller;


import com.example.DevSecOps.entity.FileEntity;
import com.example.DevSecOps.service.FileService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import org.springframework.core.io.Resource;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;


import java.io.IOException;
import java.util.List;



@RestController
@RequestMapping("/api/files")
@CrossOrigin
public class FileController {



    @Autowired
    private FileService fileService;




    @PostMapping("/upload")
    public FileEntity uploadFile(
            @RequestParam("file") MultipartFile file,
            Authentication authentication
    ) throws IOException {


        // Get username/email from JWT token
        String username = authentication.getName();


        return fileService.uploadFile(
                file,
                username
        );

    }





    @PreAuthorize("hasRole('ADMIN')")
@GetMapping("/all")
public List<FileEntity> getAllFiles()
{
    return fileService.getAllFiles();
}

    @DeleteMapping("/{id}")
public void deleteFile(
        @PathVariable Long id,
        Authentication authentication
) throws IOException {

    String username = authentication.getName();

    fileService.deleteFile(id, username);
}





 
@GetMapping("/my-files")
public List<FileEntity> getMyFiles(
        Authentication authentication
) {


    String username =
            authentication.getName();


    return fileService.getMyFiles(username);

}





    @GetMapping("/download/{filename}")
    public ResponseEntity<Resource> downloadFile(
            @PathVariable String filename
    ) throws IOException {



        Resource resource =
                fileService.downloadFile(filename);



        return ResponseEntity.ok()

                .contentType(
                        MediaType.APPLICATION_OCTET_STREAM
                )

                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" 
                        + filename 
                        + "\""
                )

                .body(resource);

    }

}