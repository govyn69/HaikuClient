package me.haiku.client.event.events;

import me.haiku.client.event.Event;

public class EventRender2D extends Event {
    private final float partialTicks;
    public EventRender2D(float partialTicks) { this.partialTicks = partialTicks; }
    public float getPartialTicks() { return partialTicks; }
}
