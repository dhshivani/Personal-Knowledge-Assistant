package com.dharshini.personal_knowledge_assistant.controller;

import com.dharshini.personal_knowledge_assistant.model.PdfDocument;
import com.dharshini.personal_knowledge_assistant.service.GeminiService;
import com.dharshini.personal_knowledge_assistant.service.PdfService;
import com.dharshini.personal_knowledge_assistant.dto.PdfDocumentDTO;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
public class PdfController {

    private final PdfService pdfService;
    private final GeminiService geminiService;

    // Constructor Injection
    public PdfController(PdfService pdfService,
                         GeminiService geminiService) {

        this.pdfService = pdfService;
        this.geminiService = geminiService;
    }

    // Upload PDF
   @PostMapping("/upload")
    public String uploadPdf(@RequestParam("file") MultipartFile file) {

    String result = pdfService.extractTextFromPdf(file);

    // If PdfService returned an error, send it back
    if (result.startsWith("Error")) {
        return result;
    }

    return "PDF uploaded and stored in MySQL successfully!";
    }

    // Ask Question
    @PostMapping("/ask")
    public String askQuestion(@RequestParam("question") String question) {

        List<PdfDocument> documents = pdfService.getAllPdfDocuments();

        if (documents.isEmpty()) {
            return "No PDF found in the database.";
        }

        StringBuilder context = new StringBuilder();

        for (PdfDocument document : documents) {
            context.append(document.getContent()).append("\n\n");
        }

        return geminiService.askGemini(context.toString(), question);
    }

    @GetMapping("/documents")
        public List<PdfDocumentDTO> getDocuments() {

        return pdfService.getAllDocuments();

    }

    @DeleteMapping("/documents/{id}")
        public String deleteDocument(@PathVariable Long id) {

        pdfService.deleteDocument(id);

        return "Document deleted successfully.";

}
}