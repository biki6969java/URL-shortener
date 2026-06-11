package com.biki.URLShortener.Service;

import com.biki.URLShortener.DTO.ClickAnalytics;
import com.biki.URLShortener.Repository.ClickAnalyticsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnalyticsService {
    @Autowired
    private ClickAnalyticsRepo clickAnalyticsRepo;
    public List<ClickAnalytics> getCLicksByShortUrl(String shortUrl){
        return clickAnalyticsRepo.findByShortUrl(shortUrl);
    }
    public long getTotalCLicks(String shortUrl){
        return clickAnalyticsRepo.countByShortUrl(shortUrl);
    }
}
