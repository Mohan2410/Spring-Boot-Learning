package com.mohan.spring_boot_learning.day04.program03;

public class WhatsAppNotification implements Notification{
	@Override
	public void send(String message) {
		System.out.println("Sending WhatsApp: "+message);
	}
}
