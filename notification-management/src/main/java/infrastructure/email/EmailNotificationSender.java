package infrastructure.email;

import domain.model.Notification;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class EmailNotificationSender {

    public void send(Notification notification) {

        log.info("Sending email to {}: {}", notification.getRecipient(), notification.getMessage());
    }
}
