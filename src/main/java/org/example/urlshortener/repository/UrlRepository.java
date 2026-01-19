package org.example.urlshortener.repository;

import org.example.urlshortener.model.UrlData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UrlRepository extends JpaRepository<UrlData, Long> {

    Optional<UrlData> findByName(String name);

    Optional<UrlData> findByOriginalUrl(String originalUrl);
}
