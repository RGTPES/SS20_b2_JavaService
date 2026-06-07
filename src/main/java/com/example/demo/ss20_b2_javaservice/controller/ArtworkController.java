package com.example.demo.ss20_b2_javaservice.controller;

import com.example.demo.ss20_b2_javaservice.dto.ArtworkDTO;
import com.example.demo.ss20_b2_javaservice.service.ArtworkService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/gallery/artworks")
public class ArtworkController {

    private final ArtworkService artworkService;

    public ArtworkController(ArtworkService artworkService) {
        this.artworkService = artworkService;
    }

    @GetMapping
    public List<ArtworkDTO> getArtworks() {
        return artworkService.getVisibleArtworks();
    }
}
