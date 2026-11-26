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
        + "Usuario: " + user.getName() + "\n"
        + "Destinatario: " + user.getEmail() + "\n" 
        + "Mensagem: " + message.getContent() + "\n"
        + "Email enviado com sucesso!" + "\n"
        + "================\n";
    }
}
