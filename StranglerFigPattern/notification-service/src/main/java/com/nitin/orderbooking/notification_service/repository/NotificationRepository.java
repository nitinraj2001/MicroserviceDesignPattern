package com.nitin.orderbooking.notification_service.repository;

import com.nitin.orderbooking.notification_service.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByUserIdOrderBySendTimeDesc(Long userId);

    List<Notification> findByOrderId(Long orderId);

}
