package com.notificationPortal.notificationPortal.service;

import org.springframework.stereotype.Service;

@Service("SMS")
public class SMSNotificationChannel implements NotificationChannel {
    private final SmsService smsService;

    public SMSNotificationChannel(SmsService smsService) {
        this.smsService = smsService;
    }

    @Override
    public boolean send(String to, String message) {
        return smsService.sendSms(to, message);
    }
}
