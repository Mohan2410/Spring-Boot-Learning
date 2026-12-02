package com.mohan.spring_boot_learning.day04.program03;

public class Application {
	public static void main(String[] args) {
		Notification notification = new SMSNotification();
		
		NotificationService service = new NotificationService(notification);
		
		service.sendNotification("Welcome to our application");
	}
}
