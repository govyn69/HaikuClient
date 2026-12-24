package me.haiku.client.notification;

import java.util.ArrayList;
import java.util.List;

public class NotificationManager {
    private final List<Notification> notifications = new ArrayList<>();

    public void add(String text) {
        notifications.add(new Notification(text, System.currentTimeMillis()));
        if (notifications.size() > 10) notifications.remove(0);
    }

    public List<Notification> getNotifications() {
        return notifications;
    }
}
