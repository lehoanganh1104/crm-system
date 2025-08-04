package infrastructure.listener;

import application.service.NotificationService;
import domain.event.UserCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserRegisteredEventListener {

    private final NotificationService notificationService;

    @EventListener
    public void onUserCreated(UserCreatedEvent event) {
        notificationService.sendWelcomeNotification(
                event.email(),
                event.fullName()
        );
    }
}
