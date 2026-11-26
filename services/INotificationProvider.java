package services;

import entities.Notification;

public interface INotificationProvider {
    String send(Notification notification);
}
