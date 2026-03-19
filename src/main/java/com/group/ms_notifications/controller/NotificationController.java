package com.group.ms_notifications.controller;

import com.group.ms_notifications.model.NotificationRecord;
import com.group.ms_notifications.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping("/send")
    public ResponseEntity<NotificationRecord> sendNotification(@RequestBody NotificationRequest request) {
        NotificationRecord saved = notificationService.sendNotification(
            request.getOrderId(),
            request.getMessage()
        );
        return ResponseEntity.ok(saved);
    }

    // DTO interno
    @lombok.Data
    public static class NotificationRequest {
        private String orderId;
        private String message;
    }
}