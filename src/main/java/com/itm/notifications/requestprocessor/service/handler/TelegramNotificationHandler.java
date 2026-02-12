package com.itm.notifications.requestprocessor.service.handler;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.itm.notifications.requestprocessor.api.dto.request.CreateNotificationRequest;
import com.itm.notifications.requestprocessor.api.enums.NotificationType;
import com.itm.notifications.requestprocessor.service.model.NotificationEvent;
import com.itm.notifications.requestprocessor.service.model.PreparedNotification;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class TelegramNotificationHandler implements NotificationHandler {

    private final ObjectMapper objectMapper;

    @Override
    public NotificationType getType() {
        return NotificationType.TG_MESSAGE;
    }

    @Override
    public PreparedNotification prepare(CreateNotificationRequest request) {
        UUID eventId = UUID.randomUUID();

        NotificationEvent event = new NotificationEvent(
                eventId, NotificationType.TG_MESSAGE, request.getMessage(), Instant.now());

        String payloadJson;

        try {
            payloadJson = objectMapper.writeValueAsString(event);
        } catch (JsonProcessingException e) {
            log.warn("Ошибка сериализации NotificationEvent, eventId={}", eventId, e);
            throw new IllegalStateException("Ошибка сериализации NotificationEvent, eventId=" + eventId, e);
        }

        return PreparedNotification.builder()
                .key(eventId.toString())
                .topic("telegram-events")
                .payload(payloadJson)
                .build();
    }
}
