package com.biki.URLShortener.Repository;

import com.biki.URLShortener.DTO.URL;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface URLRepo extends JpaRepository<URL,Long> {
    Optional<URL> findByShortUrl(String shortCode);
    void deleteByExpireAtBefore(LocalDateTime time);
    boolean existsByShortUrl(String shortUrl);
}
