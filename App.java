import entities.Message;
import entities.Notification;
import entities.User;
import services.INotificationProvider;
import services.NotificationEmailProvider;
import services.NotificationSmsProvider;
import services.NotificationWhatsappProvider;

public class App {
    void main(){
        User user = new User("Vitor S. Barros", "meuEmail@gmail.com", "+00 00 0-0000-0000");
        Message message = new Message("Enquanto você tenta refatorar o cda web pensando que tudo irá ficar bem no final,\n kurapika se afunda em uma tristeza imensurável");
        Notification notification = new Notification(user, message);

        INotificationProvider emailProvider = new NotificationEmailProvider();
        INotificationProvider smsProvider = new NotificationSmsProvider();
        INotificationProvider whatsappProvider = new NotificationWhatsappProvider();

        IO.println(emailProvider.send(notification));
        IO.println(smsProvider.send(notification));
        IO.println(whatsappProvider.send(notification));
    }
}
 