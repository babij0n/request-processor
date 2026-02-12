package com.itm.notifications.requestprocessor.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.itm.notifications.requestprocessor.api.dto.request.CreateNotificationRequest;

public interface NotificationService {
    void createNotification(CreateNotificationRequest request) throws JsonProcessingException;
}
