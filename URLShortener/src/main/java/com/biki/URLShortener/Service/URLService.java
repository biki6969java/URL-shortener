package com.biki.URLShortener.Service;

import com.biki.URLShortener.ExceptionHandler.InvalidUrlException;
import com.biki.URLShortener.ExceptionHandler.LinkExpiredException;
import com.biki.URLShortener.ExceptionHandler.ShortCodeAlreadyExistsException;
import com.biki.URLShortener.ExceptionHandler.ShortUrlNotFoundException;
import com.biki.URLShortener.DTO.URL;
import com.biki.URLShortener.Repository.URLRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class URLService {
    @Autowired
    public URLRepo urlRepo;

    public URL shortUrl(String originalUrl,String customCode){

        validateUrl(originalUrl);

        String shortCode = generateOrUseCustomCode(customCode);
        URL url = new URL();
        url.setOriginalUrl(originalUrl);
        url.setShortUrl(shortCode);
        url.setCreatedAt(LocalDateTime.now());
        url.setExpireAt(LocalDateTime.now().plusHours(24));

        urlRepo.save(url);
        return url;

    }

    public String getOriginalURL(String shortCode){
        URL url = urlRepo.findByShortUrl(shortCode).
                orElseThrow(()->new ShortUrlNotFoundException("Short URL not found"));
        if (LocalDateTime.now().isAfter(url.getExpireAt())){
            throw new LinkExpiredException("Link is expired");
        }

        return url.getOriginalUrl();
    }

    public void validateUrl(String originalUrl){
        if(originalUrl==null || originalUrl.isBlank()){
            throw new InvalidUrlException("URL cannot be empty");
        }
        if(!originalUrl.startsWith("http://") && !originalUrl.startsWith("https://")){
            throw new InvalidUrlException("URL must starts with http:// or https://");
        }
    }

    private String generateOrUseCustomCode(String customCode){
        if(customCode!=null && !customCode.isBlank()){
            if (urlRepo.existsByShortUrl(customCode)){
                throw new ShortCodeAlreadyExistsException("customCode is already taken");
            }
            return customCode;
        }
        String shortCode;
        do {
            shortCode = UUID.randomUUID().toString().substring(0,6);
        } while (urlRepo.existsByShortUrl(shortCode));

        return shortCode;
    }
    @Transactional
    @Scheduled(fixedRate = 3600000)
    public void deleteExpiredUrls(){
        urlRepo.deleteByExpireAtBefore(LocalDateTime.now());
    }
}
