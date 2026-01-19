package org.example.urlshortener.service;

import org.example.urlshortener.model.UrlData;
import org.example.urlshortener.repository.UrlRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UrlService {

    private final UrlRepository repo;

    public UrlService(UrlRepository repo) {
        this.repo = repo;
    }

    // Save OR Update
    public UrlData saveOrUpdate(String name, String originalUrl) {

        // Case 1: Same name → update URL
        var byName = repo.findByName(name);
        if (byName.isPresent()) {
            UrlData data = byName.get();
            data.setOriginalUrl(originalUrl);
            return repo.save(data);
        }

        // Case 2: Same URL → update name
        var byUrl = repo.findByOriginalUrl(originalUrl);
        if (byUrl.isPresent()) {
            UrlData data = byUrl.get();
            data.setName(name);
            return repo.save(data);
        }

        // Case 3: New entry
        return repo.save(new UrlData(name, originalUrl));
    }

    public List<UrlData> getAll() {
        return repo.findAll();
    }

    public UrlData getByName(String name) {
        return repo.findByName(name).orElse(null);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
