package io.documentsmartsearch.service;

import io.documentsmartsearch.repository.DocumentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocumentService {

    private final DocumentRepository documentRepository;

    public DocumentService(DocumentRepository documentRepository) {
        this.documentRepository = documentRepository;
    }

    public List<String> getDocuments() {
        return documentRepository.findAllDocuments();
    }
}
