package com.itm.notifications.requestprocessor.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.itm.notifications.requestprocessor.api.controller.NotificationController;
import com.itm.notifications.requestprocessor.api.dto.request.CreateNotificationRequest;
import com.itm.notifications.requestprocessor.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class NotificationControllerImpl implements NotificationController {

    private final NotificationService notificationService;

    @Override
    public void createNotification(CreateNotificationRequest request) throws JsonProcessingException {
        notificationService.createNotification(request);
    }
}
