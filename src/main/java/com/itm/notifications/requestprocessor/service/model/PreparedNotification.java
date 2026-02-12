package com.itm.notifications.requestprocessor.service.model;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class PreparedNotification {
    private String topic;
    private String key;
    private String payload;
}
