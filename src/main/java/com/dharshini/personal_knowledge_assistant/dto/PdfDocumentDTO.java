package com.dharshini.personal_knowledge_assistant.dto;

public class PdfDocumentDTO {

    private Long id;
    private String fileName;

    public PdfDocumentDTO(Long id, String fileName) {
        this.id = id;
        this.fileName = fileName;
    }

    public Long getId() {
        return id;
    }

    public String getFileName() {
        return fileName;
    }
}