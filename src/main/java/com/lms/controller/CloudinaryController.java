package com.lms.controller;

import java.io.IOException;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.lms.service.CloudinaryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/upload")
@RequiredArgsConstructor
public class CloudinaryController {

    private final CloudinaryService cloudinaryService;

    @PostMapping
    public ResponseEntity<String> uploadFile(
            @RequestParam MultipartFile file
    ) throws IOException {

        String url = cloudinaryService.uploadFile(file);

        return ResponseEntity.ok(url);

    }

}