package me.haiku.client.notification;

public class Notification {
    private final String text;
    private final long time;

    public Notification(String text, long time) {
        this.text = text;
        this.time = time;
    }

    public String getText() { return text; }
    public long getTime() { return time; }
}
