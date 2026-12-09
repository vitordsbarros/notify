package services;

import entities.Message;
import entities.Notification;
import entities.User;

public class NotificationWhatsappProvider implements INotificationProvider {
    
    @Override
    public String send(Notification notification) {
        User user = notification.getUser();
        Message message = notification.getMessage();
        
        return 
        "===== WhatsApp =====\n"
        + "Addressee: " + user.getPhoneNumber() + "\n" 
        + "Message: " + message.getContent() + "\n"
        + "WhatsApp message sent successfully!" + "\n"
        + "================\n";
    }
}
