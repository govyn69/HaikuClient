package me.haiku.client.event.events;

import me.haiku.client.event.Event;

public class EventPacket extends Event {
    private final Object packet;
    private final boolean outgoing;
    public EventPacket(Object packet, boolean outgoing) {
        this.packet = packet;
        this.outgoing = outgoing;
    }
    public Object getPacket() { return packet; }
    public boolean isOutgoing() { return outgoing; }
}
