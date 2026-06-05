package com.unchk.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@RestController
@RequestMapping("/api/upload")
@CrossOrigin("*")
public class UploadController {

    @PostMapping
    public String uploadFile(
            @RequestParam(
                    "file"
            )
            MultipartFile file
    ) throws IOException {

        String uploadDir =
                "uploads/";

        File directory =
                new File(uploadDir);

        if (!directory.exists()) {

            directory.mkdirs();

        }

        String fileName =
                file.getOriginalFilename();

        file.transferTo(

                new File(
                        uploadDir
                                + fileName
                )

        );

        return fileName;
    }
}