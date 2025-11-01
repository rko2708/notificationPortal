package com.notificationPortal.notificationPortal.DTO;

import com.notificationPortal.notificationPortal.enums.NotificationType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

@Data
public class NotificationRequest {
    @Enumerated(EnumType.STRING)
    private NotificationType type;

    private String to;

    private String message;
}
