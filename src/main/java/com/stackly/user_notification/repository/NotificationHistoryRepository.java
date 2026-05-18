package com.stackly.user_notification.repository;

import com.stackly.user_notification.entity.NotificationHistory;
import com.stackly.user_notification.entity.User;
import com.stackly.user_notification.enums.NotificationStatus;
import com.stackly.user_notification.enums.NotificationType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationHistoryRepository extends JpaRepository<NotificationHistory, Long> {

    List<NotificationHistory> findByUser(User user);

    List<NotificationHistory> findByUserAndStatus(User user, NotificationStatus status);

    List<NotificationHistory> findByUserAndNotificationType(User user, NotificationType notificationType);

    List<NotificationHistory> findByStatus(NotificationStatus status);

    List<NotificationHistory> findByNotificationType(NotificationType notificationType);
}