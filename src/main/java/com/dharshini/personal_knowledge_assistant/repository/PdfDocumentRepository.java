package com.dharshini.personal_knowledge_assistant.repository;

import com.dharshini.personal_knowledge_assistant.model.PdfDocument;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PdfDocumentRepository extends JpaRepository<PdfDocument, Long> {

}