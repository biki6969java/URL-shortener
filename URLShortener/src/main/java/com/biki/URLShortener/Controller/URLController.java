package com.biki.URLShortener.Controller;

import com.biki.URLShortener.DTO.ClickEvent;
import com.biki.URLShortener.DTO.ShortenRequest;
import com.biki.URLShortener.DTO.ShortenResponse;
import com.biki.URLShortener.DTO.URL;
import com.biki.URLShortener.Producer.AnalyticsProducer;
import com.biki.URLShortener.Service.URLService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.LocalDateTime;

@RestController
public class URLController {
    @Autowired
    private URLService urlService;

    @Autowired
    private AnalyticsProducer analyticsProducer;

    @PostMapping("/shorten")
    public ResponseEntity<ShortenResponse> shortUrl(@Valid@RequestBody ShortenRequest request, HttpServletRequest httpReq){
        URL savedUrl = urlService.shortUrl(request.getUrl(), request.getCustomCode());

        String baseUrl = httpReq.getScheme()+"://"+
                httpReq.getServerName()+":"+
                httpReq.getServerPort();

        ShortenResponse response = new ShortenResponse(
                savedUrl.getShortUrl(),
                baseUrl+"/"+savedUrl.getShortUrl(),
                savedUrl.getExpireAt()
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{shortUrl}")
    public ResponseEntity<Void> redirect(@PathVariable String shortUrl,HttpServletRequest request){
        String originalUrl = urlService.getOriginalURL(shortUrl);
        ClickEvent clickEvent = new ClickEvent();
        clickEvent.setShortUrl(shortUrl);
        clickEvent.setOriginalUrl(originalUrl);
        clickEvent.setIpAddress(request.getRemoteAddr());
        clickEvent.setUserAgent(request.getHeader("User-Agent"));
        clickEvent.setReferer(request.getHeader("Referer"));
        clickEvent.setClickedAt(LocalDateTime.now());
        analyticsProducer.sendMessage(clickEvent);
        return ResponseEntity.status(302)
                .location(URI.create(originalUrl))
                .build();
    }

}
