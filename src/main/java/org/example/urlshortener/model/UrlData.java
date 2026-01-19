package org.example.urlshortener.model;

import jakarta.persistence.*;

@Entity
@Table(name = "url_data")
public class UrlData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String name;

    @Column(unique = true, length = 1000)
    private String originalUrl;

    @Column(nullable = false)
    private Long clickCount = 0L;

    public UrlData() {}

    public UrlData(String name, String originalUrl) {
        this.name = name;
        this.originalUrl = originalUrl;
        this.clickCount = 0L;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getOriginalUrl() {
        return originalUrl;
    }

    public Long getClickCount() {
        return clickCount;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setOriginalUrl(String originalUrl) {
        this.originalUrl = originalUrl;
    }

    public void setClickCount(Long clickCount) {
        this.clickCount = clickCount;
    }
}
