package com.biki.URLShortener.Consumer;

import com.biki.URLShortener.DTO.ClickAnalytics;
import com.biki.URLShortener.DTO.ClickEvent;
import com.biki.URLShortener.Repository.ClickAnalyticsRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AnalyticsConsumer {

    private static final Logger LOGGER = LoggerFactory.getLogger(AnalyticsConsumer.class);

    private final ClickAnalyticsRepo clickAnalyticsRepo;

    public AnalyticsConsumer(ClickAnalyticsRepo clickAnalyticsRepo) {
        this.clickAnalyticsRepo = clickAnalyticsRepo;
    }

    @Transactional
    @RabbitListener(queues = "${rabbitmq.queue.name}")
    public void consumeClickEvent(ClickEvent clickEvent) {
        LOGGER.info("Received click event for shortUrl={}", clickEvent.getShortUrl());

        ClickAnalytics analytics = new ClickAnalytics();
        analytics.setShortUrl(clickEvent.getShortUrl());
        analytics.setOriginalUrl(clickEvent.getOriginalUrl());
        analytics.setIpAddress(clickEvent.getIpAddress());
        analytics.setUserAgent(clickEvent.getUserAgent());
        analytics.setReferer(clickEvent.getReferer());
        analytics.setClickedAt(clickEvent.getClickedAt());

        clickAnalyticsRepo.save(analytics);

        LOGGER.info("Saved click analytics for shortUrl={}", clickEvent.getShortUrl());
    }
}