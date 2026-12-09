package services;

import entities.Message;
import entities.Notification;
import entities.User;

public class NotificationEmailProvider implements INotificationProvider {
    
    @Override
    public String send(Notification notification) {
        User user = notification.getUser();
        Message message = notification.getMessage();
        
        return 
        "===== Email =====\n"
        + "User: " + user.getName() + "\n"
        + "Addressee: " + user.getEmail() + "\n" 
        + "Message: " + message.getContent() + "\n"
        + "Email sent successfully!" + "\n"
        + "================\n";
    }
}
