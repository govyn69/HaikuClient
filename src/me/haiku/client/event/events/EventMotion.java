package me.haiku.client.event.events;

import me.haiku.client.event.Event;

public class EventMotion extends Event {
    private final boolean pre;
    public EventMotion(boolean pre) { this.pre = pre; }
    public boolean isPre() { return pre; }
}
