package com.chatwithpdf.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.chatwithpdf.service.MemoryStore;
import com.chatwithpdf.service.PdfService;

@RestController
@CrossOrigin(origins = "*")
public class UploadController {

    @Autowired
    private PdfService pdfService;

    @Autowired
    private MemoryStore memoryStore;

    @PostMapping("/upload")
    public String uploadPdf(@RequestParam("file") MultipartFile file) throws IOException {

        String pdfText = pdfService.extractText(file);

        memoryStore.setPdfText(pdfText);

        return "PDF uploaded successfully!";
    }
    
}