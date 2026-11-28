package com.notificationServiceInterface;

public class SMSNotificationService implements NotificationService {

	@Override
	public void send(String msg) {
		System.out.println("SMS Received:"+msg);
		
	}

	@Override
	public String getNotificationStatus() {

		return "Whatsapp Message Send Successfully..";
	}

}
