package com.mohan.spring_boot_learning.day04.program03;

public class EmailNotification implements Notification{
	@Override
	public void send(String message) {
		System.out.println("Sending email: "+message);
	}
}
