package com.example.DevSecOps.service;

import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;

@Service
public class FileHashService {


    public String generateHash(File file) throws Exception {


        MessageDigest digest =
                MessageDigest.getInstance("SHA-256");


        FileInputStream fis =
                new FileInputStream(file);


        byte[] byteBuffer = new byte[1024];

        int bytesRead;


        while((bytesRead = fis.read(byteBuffer)) != -1){

            digest.update(byteBuffer,0,bytesRead);

        }


        fis.close();


        byte[] hashBytes = digest.digest();


        StringBuilder hexString =
                new StringBuilder();


        for(byte b : hashBytes){

            String hex =
                    Integer.toHexString(0xff & b);

            if(hex.length()==1)
                hexString.append('0');

            hexString.append(hex);
        }


        return hexString.toString();
    }
}