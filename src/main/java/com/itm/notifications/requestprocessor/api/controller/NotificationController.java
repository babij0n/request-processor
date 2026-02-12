package com.itm.notifications.requestprocessor.api.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.itm.notifications.requestprocessor.api.dto.request.CreateNotificationRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

import static com.itm.notifications.requestprocessor.api.constants.ApiConstants.BASE_NOTIFICATION_URL;

@RequestMapping(BASE_NOTIFICATION_URL)
public interface NotificationController {

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    void createNotification(@Valid @RequestBody CreateNotificationRequest request) throws JsonProcessingException;
}
