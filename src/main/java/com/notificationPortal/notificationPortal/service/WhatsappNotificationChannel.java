package com.notificationPortal.notificationPortal.service;

public class WhatsappNotificationChannel implements NotificationChannel {
    public boolean send(String to, String message) {
        return true;
    }
}
