package com.notificationServiceInterface;

public class WhatsappNotificationService implements NotificationService{

	@Override
	public void send(String msg) {
		System.out.println("Whatsapp Message Reccieved :"+msg);
		
	}

	@Override
	public String getNotificationStatus() {
		
		return "Whatsapp Message Successfully..";
	}

}
