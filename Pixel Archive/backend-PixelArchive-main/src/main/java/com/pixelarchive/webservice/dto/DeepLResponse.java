package com.pixelarchive.webservice.dto;

public class DeepLResponse {
    private java.util.List<Translation> translations;
    public java.util.List<Translation> getTranslations() { return translations; }
    public void setTranslations(java.util.List<Translation> t) { this.translations = t; }
    public static class Translation {
        private String text;
        public String getText() { return text; }
        public void setText(String t) { this.text = t; }
    }
}