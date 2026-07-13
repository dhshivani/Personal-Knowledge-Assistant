package com.dharshini.personal_knowledge_assistant.service;

import com.dharshini.personal_knowledge_assistant.model.PdfDocument;
import com.dharshini.personal_knowledge_assistant.repository.PdfDocumentRepository;
import com.dharshini.personal_knowledge_assistant.dto.PdfDocumentDTO;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.List;

@Service
public class PdfService {

    private final PdfDocumentRepository pdfDocumentRepository;

    // Constructor Injection
    public PdfService(PdfDocumentRepository pdfDocumentRepository) {
        this.pdfDocumentRepository = pdfDocumentRepository;
    }
    public List<PdfDocumentDTO> getAllDocuments() {

        List<PdfDocument> documents = pdfDocumentRepository.findAll();

        return documents.stream()
            .map(document -> new PdfDocumentDTO(
                    document.getId(),
                    document.getFileName()))
            .toList();
    }

    public List<PdfDocument> getAllPdfDocuments() {
        return pdfDocumentRepository.findAll();
    }

    public void deleteDocument(Long id) {

        pdfDocumentRepository.deleteById(id);

    }

    public String extractTextFromPdf(MultipartFile file) {
        if (!file.getOriginalFilename().toLowerCase().endsWith(".pdf")) {
            return "Error: Only PDF files are allowed.";
    }

        try (InputStream inputStream = file.getInputStream();
             PDDocument document = Loader.loadPDF(inputStream.readAllBytes())) {


            PDFTextStripper pdfStripper = new PDFTextStripper();

            String text = pdfStripper.getText(document);


            // Cleaning extracted text
            text = text.replaceAll("\\s+", " ").trim();


            // Creating PdfDocument object
            PdfDocument pdfDocument = new PdfDocument();

            pdfDocument.setFileName(file.getOriginalFilename());
            pdfDocument.setContent(text);


            // Saving PDF details into MySQL
            pdfDocumentRepository.save(pdfDocument);

            return text;


        } catch (Exception e) {

            return "Error reading PDF: " + e.getMessage();

        }
    }
}