package com.mohan.spring_boot_learning.day04;

class NotificationService{
	public void sendNotification(String type, String message) {
		if(type.equalsIgnoreCase("email")) {
			System.out.println("Sending email: "+message);
		}else if(type.equalsIgnoreCase("sms")) {
			System.out.println("Sending SMS: "+message);
		}else {
			throw new RuntimeException("Invalid transfer type");
		}
	}
}
public class Program02Main {
	public static void main(String[] args) {
		NotificationService service = new NotificationService();
		service.sendNotification("email", "Hello Customer");
		service.sendNotification("sms", "Your OTP is 9010");
	}
}


/*The above approach have the issue like:
	-If one client in future wants the whatsapp up notification
	-Another client wants the Teligram notification 
	....
	....
	then we need to modify the existing NotificationService class and the new notifications
	based on the client request
	-So, every new feature or functionality we need to modify the existing classes
	
	so build the Interface over Concrete classes
*/