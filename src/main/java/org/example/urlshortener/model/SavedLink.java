package org.example.urlshortener.model;

public class SavedLink {

    private String name;
    private String url;

    public SavedLink(String name, String url) {
        this.name = name;
        this.url = url;
    }

    public String getName() {
        return name;
    }

    public String getUrl() {
        return url;
    }
}
