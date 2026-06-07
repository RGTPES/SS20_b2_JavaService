package com.example.demo.ss20_b2_javaservice.repository;

import com.example.demo.ss20_b2_javaservice.entity.Artwork;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArtworkRepository extends JpaRepository<Artwork, Long> {
}
