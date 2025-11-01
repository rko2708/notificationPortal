package com.notificationPortal.notificationPortal.service;

public interface NotificationChannel {
    boolean send(String to, String message);
}
