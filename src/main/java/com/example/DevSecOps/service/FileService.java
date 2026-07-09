package com.example.DevSecOps.service;

import com.example.DevSecOps.entity.FileEntity;
import com.example.DevSecOps.exception.FileValidationException;
import com.example.DevSecOps.repository.FileRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;

import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;


@Service
public class FileService {


    private final String FOLDER_PATH =
            System.getProperty("user.dir") + "/uploads/";


    @Autowired
    private FileRepository fileRepository;


    @Autowired
    private AuditService auditService;


    @Autowired
    private FileValidationService fileValidationService;


    @Autowired
    private FileHashService fileHashService;


    @Autowired
    private VirusScanService virusScanService;



    public FileEntity uploadFile(MultipartFile file, String username)
            throws IOException {


        // 1. Validate file
        fileValidationService.validateFile(file);



        String storedName =
                UUID.randomUUID()
                + "_"
                + file.getOriginalFilename();



        // 2. Create upload directory

        File uploadDir = new File(FOLDER_PATH);


        if(!uploadDir.exists()){

            uploadDir.mkdirs();

        }



        File destination =
                new File(FOLDER_PATH + storedName);



        // 3. Save file

        file.transferTo(destination);



        System.out.println(
                "File saved: "
                + destination.getAbsolutePath()
        );



        // 4. Virus Scan

        boolean safe =
                virusScanService.scanFile(destination);



        if(!safe){

            destination.delete();


            throw new FileValidationException(
                    "Virus detected in file"
            );

        }



        // 5. Generate SHA-256 hash

        String fileHash;


        try{

            fileHash =
                    fileHashService.generateHash(destination);


        }catch(Exception e){


            destination.delete();


            throw new IOException(
                    "Failed to generate file hash"
            );

        }




        // 6. Save metadata

        FileEntity f = new FileEntity();


        f.setOriginalFileName(
                file.getOriginalFilename()
        );


        f.setStoredFileName(
                storedName
        );


        f.setFileType(
                file.getContentType()
        );


        f.setFileSize(
                file.getSize()
        );


        f.setScanStatus(
                "SAFE"
        );


        f.setUploadDate(
                LocalDateTime.now()
        );


        f.setUploadedBy(
                username
        );


        f.setFileHash(
                fileHash
        );



        FileEntity savedFile =
                fileRepository.save(f);



        // 7. Audit log

        auditService.log(
                username,
                "UPLOAD",
                "Uploaded file: "
                + file.getOriginalFilename()
        );



        return savedFile;

    }







    public Resource downloadFile(String filename)
            throws MalformedURLException {


        Path filePath =
                Paths.get(FOLDER_PATH)
                .resolve(filename)
                .normalize();



        Resource resource =
                new UrlResource(
                        filePath.toUri()
                );



        if(resource.exists()
                && resource.isReadable()){


            return resource;


        }else{


            throw new RuntimeException(
                    "File not found: " + filename
            );

        }

    }







    public List<FileEntity> getAllFiles(){

        return fileRepository.findAll();

    }





    public List<FileEntity> getMyFiles(String username){

        return fileRepository.findByUploadedBy(username);

    }






    public void deleteFile(Long id, String username)
            throws IOException {


        FileEntity file =
                fileRepository
                .findByIdAndUploadedBy(id, username)
                .orElseThrow(() ->
                        new RuntimeException(
                                "File not found or access denied"
                        )
                );



        // Delete physical file

        Path path =
                Paths.get(
                        FOLDER_PATH,
                        file.getStoredFileName()
                );



        Files.deleteIfExists(path);



        // Delete database record

        fileRepository.delete(file);



        // Audit log

        auditService.log(
                username,
                "DELETE",
                "Deleted file: "
                + file.getOriginalFileName()
        );

    }

}