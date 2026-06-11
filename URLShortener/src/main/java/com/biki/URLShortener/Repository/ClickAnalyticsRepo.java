package com.biki.URLShortener.Repository;

import com.biki.URLShortener.DTO.ClickAnalytics;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClickAnalyticsRepo extends JpaRepository<ClickAnalytics,Long>{
    List<ClickAnalytics> findByShortUrl(String shortUrl);
    long countByShortUrl(String shortUrl);
}
