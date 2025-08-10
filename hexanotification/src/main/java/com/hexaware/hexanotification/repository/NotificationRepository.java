package com.hexaware.hexanotification.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hexaware.hexanotification.model.Notification;

public interface NotificationRepository extends JpaRepository<Notification, String> {

}
