package com.itm.notifications.requestprocessor.exception;

public class NotificationHandlerNotFoundException extends RuntimeException {
    public NotificationHandlerNotFoundException(String message){
        super(message);
    }
}
