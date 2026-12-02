package com.mohan.spring_boot_learning.day04.program03;

public class SMSNotification implements Notification{
	@Override
	public void send(String message) {
		System.out.println("Sending SMS: "+message);
	}
}
