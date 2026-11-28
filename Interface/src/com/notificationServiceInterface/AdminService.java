package com.notificationServiceInterface;

public class AdminService {

	public static void main(String[] args) {
		
		NotificationService notification;
		
		System.out.println("...Email...");
		notification = new EmailNotificationService();
		notification.send("Your Order has been placed");
		System.out.println(notification.getNotificationStatus());
		System.out.println();
		
		System.out.println("...SMS...");
		notification = new WhatsappNotificationService();
		notification.send("Your Order is Shipped and is out for the delivery.You can also track your order");
		System.out.println(notification.getNotificationStatus());
		System.out.println();
		
		System.out.println("...Whatsapp...");
		notification = new SMSNotificationService();
		notification.send("Your Otp is : 2322");
		System.out.println(notification.getNotificationStatus());
		
	}
}
