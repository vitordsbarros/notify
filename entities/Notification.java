package entities;

public class Notification {
    private User user;
    private Message message;
    
    public Notification(User user, Message message) {
        this.user = user;
        this.message = message;
    }

    public Notification() {
        
    }

    public User getUser() {
        return user;
    }

    public Message getMessage() {
        return message;
    }
}
