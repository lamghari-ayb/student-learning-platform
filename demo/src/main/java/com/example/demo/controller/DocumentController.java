package com.example.demo.controller;

import com.example.demo.entity.Document;
import com.example.demo.repository.DocumentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/documents")
public class DocumentController {

    private final DocumentRepository documentRepository;

    public DocumentController(DocumentRepository documentRepository) {
        this.documentRepository = documentRepository;
    }

    @GetMapping
    public List<Document> getAllDocuments() {
        return documentRepository.findAll();
    }

    @PostMapping
    public Document addDocument(@RequestBody Document document) {
        return documentRepository.save(document);
    }

    @GetMapping("/course/{courseId}")
    public List<Document> getDocumentsByCourse(@PathVariable Long courseId) {
        return documentRepository.findByCourseId(courseId);
    }
}