package com.biki.URLShortener.Controller;

import com.biki.URLShortener.DTO.ClickAnalytics;
import com.biki.URLShortener.Service.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    @Autowired
    private AnalyticsService analyticsService;

    @GetMapping("/{shortUrl}")
    public ResponseEntity<List<ClickAnalytics>> getAnalytics(@PathVariable String shortUrl){
        return ResponseEntity.ok(analyticsService.getCLicksByShortUrl(shortUrl));
    }
    @GetMapping("/{shortUrl}/count")
    public ResponseEntity<Long> getTotalClicks(@PathVariable String shortUrl){
        return ResponseEntity.ok(analyticsService.getTotalCLicks(shortUrl));
    }
}
