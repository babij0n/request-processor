package com.itm.notifications.requestprocessor.api.dto.request;

import com.itm.notifications.requestprocessor.api.enums.NotificationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateNotificationRequest {
    @NotNull
    private NotificationType type;

    @NotBlank
    private String message;
}
