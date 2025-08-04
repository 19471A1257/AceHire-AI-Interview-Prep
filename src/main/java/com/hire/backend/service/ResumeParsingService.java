package com.hire.backend.service;

import com.hire.backend.entity.Resume;
import com.hire.backend.repository.ResumeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
@RequiredArgsConstructor
public class ResumeParsingService {

    private final ResumeRepository resumeRepository;

    public Resume parseAndSave(MultipartFile file) throws IOException {
        // Dummy parser - replace with real logic or OpenAI/NLP later
        Resume resume = Resume.builder()
                .name("John Doe")
                .email("john@example.com")
                .phone("1234567890")
                .summary("Experienced software engineer with expertise in Spring Boot and REST APIs.")
                .build();
        return resumeRepository.save(resume);
    }
}
