package com.notificationServiceInterface;

public class EmailNotificationService implements NotificationService{

	@Override
	public void send(String msg) {
		System.out.println("Email Send:"+msg);
	}

	@Override
	public String getNotificationStatus() {
		
		return "Email Send Successfully..";
	}

}
