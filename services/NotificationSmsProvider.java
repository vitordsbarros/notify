package services;

import entities.Message;
import entities.Notification;
import entities.User;

public class NotificationSmsProvider implements INotificationProvider {
    
    @Override
    public String send(Notification notification) {
        User user = notification.getUser();
        Message message = notification.getMessage();
        
        return 
        "===== SMS =====\n"
        + "User: " + user.getName() + "\n"
        + "Addressee: " + user.getPhoneNumber() + "\n" 
        + "Message: " + message.getContent() + "\n"
        + "SMS sent successfully!" + "\n"
        + "================\n";
    }
}
