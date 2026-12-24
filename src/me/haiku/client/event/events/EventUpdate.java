package me.haiku.client.event.events;

import me.haiku.client.event.Event;

public class EventUpdate extends Event {
    private final boolean pre;
    public EventUpdate(boolean pre) { this.pre = pre; }
    public boolean isPre() { return pre; }
}
