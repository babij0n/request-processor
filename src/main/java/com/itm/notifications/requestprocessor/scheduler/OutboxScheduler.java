package com.itm.notifications.requestprocessor.scheduler;

import com.itm.notifications.requestprocessor.config.OutboxProperties;
import com.itm.notifications.requestprocessor.entity.NotificationOutboxEntity;
import com.itm.notifications.requestprocessor.repository.NotificationOutboxRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.concurrent.ExecutionException;

@Component
@RequiredArgsConstructor
@Slf4j
public class OutboxScheduler {

    private final OutboxProperties properties;
    private final NotificationOutboxRepository repository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    @Scheduled(fixedDelayString = "${outbox.delay-ms}")
    @Transactional
    public void publishOutbox() {
        List<NotificationOutboxEntity> batch =
                repository.lockNextBatch(properties.getBatchSize());
        for (NotificationOutboxEntity record : batch) {
            try {
                kafkaTemplate.send(record.getTopic(), record.getKey(), record.getValue()).get();
                repository.markSent(record.getId());
            } catch (Exception e) {
                repository.incrementAttempt(record.getId());
                log.warn("Не удалось отправить сообщение. outboxId={}, topic={}, key={}",
                        record.getId(), record.getTopic(), record.getKey(), e);
            }
        }
    }
}
