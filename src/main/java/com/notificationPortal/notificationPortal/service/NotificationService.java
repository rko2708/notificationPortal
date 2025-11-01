package com.notificationPortal.notificationPortal.service;

import com.notificationPortal.notificationPortal.DTO.NotificationRequest;
import com.notificationPortal.notificationPortal.entity.Notification;
import com.notificationPortal.notificationPortal.enums.NotificationStatus;
import com.notificationPortal.notificationPortal.enums.NotificationType;
import com.notificationPortal.notificationPortal.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class NotificationService {
    private final NotificationRepository notificationRepository;

    private final Map<String, NotificationChannel> channelMap;

    @Value("${notification.from.number}")
    private String fromNumber;

    @Value("${notification.from.email}")
    private String fromEmail;

    public void sendNotification(NotificationRequest request) {
        NotificationChannel notificationChannel = channelMap.get(request.getType().name());
        if (notificationChannel == null) {
            throw new IllegalArgumentException("Unsupported notification type: " + request.getType());
        }

        System.out.println("here " + notificationChannel);
        boolean success = notificationChannel.send(request.getTo(), request.getMessage());
        System.out.println("success " + success);
        Notification notification = Notification.builder()
                .type(request.getType())
                .toAddress(request.getTo())
                .fromAddress(
                        request.getType() == NotificationType.EMAIL ? fromEmail : fromNumber
                )
                .message(request.getMessage())
                .status(NotificationStatus.valueOf(success ? "SUCCESS" : "FAILED"))
                .createdAt(LocalDateTime.now())
                .build();

        notificationRepository.save(notification);
    }
}
