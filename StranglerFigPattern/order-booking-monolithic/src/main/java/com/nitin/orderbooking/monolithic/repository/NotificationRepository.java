package com.nitin.orderbooking.monolithic.repository;

import com.nitin.orderbooking.monolithic.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

}
