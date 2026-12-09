import entities.Message;
import entities.Notification;
import entities.User;
import services.INotificationProvider;
import services.NotificationEmailProvider;
import services.NotificationSmsProvider;
import services.NotificationWhatsappProvider;

public class App {
    void main(){
        User user = new User("Username", "meuEmail@gmail.com", "+00 00 0-0000-0000");
        Message message = new Message("Message sent successfully; please rate this study!");
        Notification notification = new Notification(user, message);

        INotificationProvider emailProvider = new NotificationEmailProvider();
        INotificationProvider smsProvider = new NotificationSmsProvider();
        INotificationProvider whatsappProvider = new NotificationWhatsappProvider();

        IO.println(emailProvider.send(notification));
        IO.println(smsProvider.send(notification));
        IO.println(whatsappProvider.send(notification));
    }
}
 
