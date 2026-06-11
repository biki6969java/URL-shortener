package com.biki.URLShortener.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShortenResponse {
    private String shortCode;
    private String shortUrl;
    private LocalDateTime expireAt;
}

