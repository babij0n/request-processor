package com.itm.notifications.requestprocessor.service.handler;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.itm.notifications.requestprocessor.api.dto.request.CreateNotificationRequest;
import com.itm.notifications.requestprocessor.api.enums.NotificationType;
import com.itm.notifications.requestprocessor.service.model.PreparedNotification;

public interface NotificationHandler {

    NotificationType getType();
    PreparedNotification prepare(CreateNotificationRequest request) throws JsonProcessingException;
}
