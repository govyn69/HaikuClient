package me.haiku.client.event;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.Event;

public class EventBus {
    private final net.minecraftforge.fml.common.eventhandler.EventBus forgeBus = new net.minecraftforge.fml.common.eventhandler.EventBus();

    public void register(Object listener) { forgeBus.register(listener); }
    public void unregister(Object listener) { forgeBus.unregister(listener); }
    public void post(Event event) { forgeBus.post(event); }
}
