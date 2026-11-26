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
        + "Usuario: " + user.getName() + "\n"
        + "Destinatario: " + user.getPhoneNumber() + "\n" 
        + "Mensagem: " + message.getContent() + "\n"
        + "SMS enviado com sucesso!" + "\n"
        + "================\n";
    }
}
