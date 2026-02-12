package com.itm.notifications.requestprocessor.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.itm.notifications.requestprocessor.api.dto.request.CreateNotificationRequest;
import com.itm.notifications.requestprocessor.api.enums.NotificationType;
import com.itm.notifications.requestprocessor.entity.NotificationOutboxEntity;
import com.itm.notifications.requestprocessor.exception.NotificationHandlerNotFoundException;
import com.itm.notifications.requestprocessor.repository.NotificationOutboxRepository;
import com.itm.notifications.requestprocessor.service.NotificationService;
import com.itm.notifications.requestprocessor.service.handler.NotificationHandler;
import com.itm.notifications.requestprocessor.service.model.PreparedNotification;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
public class NotificationServiceImpl implements NotificationService {

    private final NotificationOutboxRepository notificationOutboxRepository;

    private final Map<NotificationType, NotificationHandler> handlerByType;

    public NotificationServiceImpl(List<NotificationHandler> handlers, NotificationOutboxRepository notificationOutboxRepository) {
        this.notificationOutboxRepository = notificationOutboxRepository;
        handlerByType = new EnumMap<>(NotificationType.class);
        for (NotificationHandler h : handlers) {
            NotificationType type = h.getType();

            if (handlerByType.containsKey(type)) {
                throw new IllegalStateException("Дубликат типа хендлера");
            }
            handlerByType.put(type, h);
        }
    }

    @Override
    @Transactional
    public void createNotification(CreateNotificationRequest request) throws JsonProcessingException {
        log.info("Принят запрос Type: {}, Длина сообщения: {}",
                request.getType(),
                request.getMessage().length());
        NotificationHandler handler = Optional.ofNullable(handlerByType.get(request.getType()))
                .orElseThrow(() ->
                new NotificationHandlerNotFoundException("No handler for type " + request.getType()));

        PreparedNotification prepared = handler.prepare(request);
        NotificationOutboxEntity entity = new NotificationOutboxEntity();
        entity.setId(UUID.randomUUID());
        entity.setTopic(prepared.getTopic());
        entity.setKey(prepared.getKey());
        entity.setValue(prepared.getPayload());
        entity.setSent(false);
        entity.setAttempt(1);

        notificationOutboxRepository.save(entity);

        log.info(
                "Подготовлено сообщение для отправки. Key: {}, Payload: {}, topic: {}",
                prepared.getKey(),
                prepared.getPayload(),
                prepared.getTopic()
        );
    }
}
