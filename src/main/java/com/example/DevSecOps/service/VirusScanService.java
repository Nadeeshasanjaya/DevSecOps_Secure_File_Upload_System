package com.example.DevSecOps.service;


import org.springframework.stereotype.Service;

import java.io.File;
import java.io.BufferedReader;
import java.io.InputStreamReader;


@Service
public class VirusScanService {


    public boolean scanFile(File file){


        try{


            ProcessBuilder builder =
                    new ProcessBuilder(
                            "clamscan",
                            file.getAbsolutePath()
                    );


            Process process =
                    builder.start();



            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    process.getInputStream()
                            )
                    );



            String line;


            while((line = reader.readLine()) != null){


                System.out.println(line);


                if(line.contains("FOUND")){

                    return false;

                }

            }



            process.waitFor();



            return true;



        }catch(Exception e){


            throw new RuntimeException(
                    "ClamAV scan failed"
            );

        }

    }

}