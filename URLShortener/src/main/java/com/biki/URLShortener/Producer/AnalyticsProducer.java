package com.biki.URLShortener.Producer;

import com.biki.URLShortener.DTO.ClickEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class AnalyticsProducer {
    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.routing.key}")
    private String click_routingKey;

    private final RabbitTemplate rabbitTemplate;
    private static final Logger logger = LoggerFactory.getLogger(AnalyticsProducer.class);

    public AnalyticsProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendMessage(ClickEvent clickEvent){
        logger.info("Sending click event for shortUrl={}", clickEvent.getShortUrl());
        rabbitTemplate.convertAndSend(exchange,click_routingKey,clickEvent);
    }
}
