package com.itm.notifications.requestprocessor.service.model;

import com.itm.notifications.requestprocessor.api.enums.NotificationType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class NotificationEvent {
    private UUID id;
    private NotificationType type;
    private String message;
    private Instant createdAt;
}
