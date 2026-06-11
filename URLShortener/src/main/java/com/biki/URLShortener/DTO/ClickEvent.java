package com.biki.URLShortener.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClickEvent {
    private String shortUrl;
    private String originalUrl;
    private String ipAddress;
    private String userAgent;
    private String referer;
    private LocalDateTime clickedAt;
}
