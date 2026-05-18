package com.stackly.user_notification.repository;

import com.stackly.user_notification.entity.NotificationPreference;
import com.stackly.user_notification.entity.User;
import com.stackly.user_notification.enums.NotificationType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NotificationPreferenceRepository extends JpaRepository<NotificationPreference, Long> {

    List<NotificationPreference> findByUser(User user);

    Optional<NotificationPreference> findByUserAndNotificationType(User user, NotificationType notificationType);

    boolean existsByUserAndNotificationType(User user, NotificationType notificationType);
}