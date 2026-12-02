package com.mohan.spring_boot_learning.day04.program03;

public class NotificationService {
	Notification notification;
	
	public NotificationService(Notification notification) {
		this.notification = notification;
	}
	
	public void sendNotification(String message) {
		notification.send(message);
	}
}
