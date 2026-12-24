package me.haiku.client.module.modules.player;

import me.haiku.client.event.events.EventUpdate;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import me.haiku.client.setting.NumberSetting;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class Timer extends Module {
    private final NumberSetting timerSpeed = new NumberSetting("Speed", 1.0, 0.1, 10.0, 0.1);

    public Timer() {
        super("Timer", "Changes game timer speed", Category.PLAYER);
        addSetting(timerSpeed);
    }

    @Override
    protected void onEnable() {
        mc.timer.timerSpeed = timerSpeed.getValue().floatValue();
    }

    @Override
    protected void onDisable() {
        mc.timer.timerSpeed = 1.0f;
    }

    @Override
    public void onUpdate() {
        mc.timer.timerSpeed = timerSpeed.getValue().floatValue();
    }

    @Override
    public void onRender2D(float partialTicks) {}

    @Override
    public void onRender3D(float partialTicks) {}

    @SubscribeEvent
    public void onUpdate(EventUpdate event) {
        if (!event.isPre()) return;
        onUpdate();
    }

    @Override
    public void onPacketSend(Object packet) {}

    @Override
    public void onPacketReceive(Object packet) {}

    @Override
    public void onAttack(Entity target) {}
}
