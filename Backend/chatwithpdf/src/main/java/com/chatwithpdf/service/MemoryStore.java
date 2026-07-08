package com.chatwithpdf.service;

import org.springframework.stereotype.Component;

@Component
public class MemoryStore {

    private String pdfText;

    public String getPdfText() {
        return pdfText;
    }

    public void setPdfText(String pdfText) {
        this.pdfText = pdfText;
    }
}