package infrastructure.adapter;

import domain.model.Notification;
import domain.repository.NotificationRepository;
import infrastructure.persistence.JpaNotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class NotificationRepositoryAdapter implements NotificationRepository {

    private final JpaNotificationRepository jpaRepo;

    @Override
    public Notification save(Notification notification) {
        return jpaRepo.save(notification);
    }

    @Override
    public List<Notification> findAll() {
            return jpaRepo.findAll();
    }
}
