package com.dharshini.personal_knowledge_assistant.model;

import jakarta.persistence.*;

@Entity
public class PdfDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String fileName;

    @Lob
    private String content;


    // Getter for id
    public Long getId() {
        return id;
    }


    // Setter for id
    public void setId(Long id) {
        this.id = id;
    }


    // Getter for fileName
    public String getFileName() {
        return fileName;
    }


    // Setter for fileName
    public void setFileName(String fileName) {
        this.fileName = fileName;
    }


    // Getter for content
    public String getContent() {
        return content;
    }


    // Setter for content
    public void setContent(String content) {
        this.content = content;
    }
}