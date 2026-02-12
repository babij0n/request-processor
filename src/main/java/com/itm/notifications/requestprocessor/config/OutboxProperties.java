package com.itm.notifications.requestprocessor.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "outbox")
@Getter
@Setter
public class OutboxProperties {

    int batchSize;
    long delayMs;
}
