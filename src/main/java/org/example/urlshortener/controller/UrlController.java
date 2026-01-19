package org.example.urlshortener.controller;

import org.example.urlshortener.model.UrlData;
import org.example.urlshortener.service.UrlService;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
public class UrlController {

    private final UrlService service;

    public UrlController(UrlService service) {
        this.service = service;
    }

    // Save or Update
    @PostMapping("/links")
    public UrlData save(@RequestBody UrlData body) {
        return service.saveOrUpdate(body.getName(), body.getOriginalUrl());
    }

    // Get all links
    @GetMapping("/links")
    public List<UrlData> all() {
        return service.getAll();
    }

    // Delete link
    @DeleteMapping("/links/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    // 🚀 FIXED REDIRECT ENDPOINT
    @GetMapping("/go/{name}")
    public void go(@PathVariable String name, HttpServletResponse response) throws IOException {
        UrlData data = service.getByName(name);

        if (data == null) {
            response.sendError(404, "Link not found");
            return;
        }

        response.sendRedirect(data.getOriginalUrl());
    }
}
