package com.group.ms_notifications.service;

import com.group.ms_notifications.model.NotificationRecord;
import com.group.ms_notifications.repository.NotificationRepository;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationRecord sendNotification(String orderId, String message) {
        NotificationRecord record = new NotificationRecord();
        record.setOrderId(orderId);
        record.setMessage(message);
        return notificationRepository.save(record);
    }
}