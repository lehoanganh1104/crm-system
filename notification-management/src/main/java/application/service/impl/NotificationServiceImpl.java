package application.service.impl;

import application.service.NotificationService;
import domain.model.Notification;
import domain.repository.NotificationRepository;
import infrastructure.email.EmailNotificationSender;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final EmailNotificationSender emailNotificationSender;

    @Override
    public void sendWelcomeNotification(String email, String fullName) {
        Notification notification = Notification.builder()
                .recipient(email)
                .message("Welcome, " + fullName + "!")
                .channel("EMAIL")
                .status("SENT")
                .createdAt(LocalDateTime.now())
                .sentAt(LocalDateTime.now())
                .build();

        notificationRepository.save(notification);
        emailNotificationSender.send(notification);
    }
}
