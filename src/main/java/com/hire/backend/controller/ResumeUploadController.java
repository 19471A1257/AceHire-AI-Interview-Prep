package com.hire.backend.controller;

import com.hire.backend.entity.Resume;
import com.hire.backend.service.ResumeParsingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/resumes")
@RequiredArgsConstructor
public class ResumeUploadController {

    private final ResumeParsingService parsingService;

    @PostMapping("/upload")
    public ResponseEntity<Resume> uploadResume(@RequestParam("file") MultipartFile file) throws IOException {
        Resume resume = parsingService.parseAndSave(file);
        return ResponseEntity.ok(resume);
    }
}
