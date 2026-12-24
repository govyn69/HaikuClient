package me.haiku.client.module.modules.player;

import me.haiku.client.event.events.EventMotion;
import me.haiku.client.event.events.EventUpdate;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class Blink extends Module {
    private int blinkTicks;

    public Blink() {
        super("Blink", "Teleports forward", Category.PLAYER);
    }

    @Override
    protected void onEnable() {
        blinkTicks = 0;
    }

    @Override
    protected void onDisable() {}

    @Override
    public void onUpdate() {
        if (blinkTicks > 0) blinkTicks--;
    }

    @Override
    public void onRender2D(float partialTicks) {}

    @Override
    public void onRender3D(float partialTicks) {}

    @SubscribeEvent
    public void onMotion(EventMotion event) {
        if (!event.isPre()) return;
        if (mc.thePlayer == null) return;
        if (mc.gameSettings.keyBindForward.pressed && blinkTicks <= 0) {
            mc.thePlayer.setPosition(mc.thePlayer.posX + 5.0, mc.thePlayer.posY, mc.thePlayer.posZ + 5.0);
            blinkTicks = 10;
        }
    }

    @Override
    public void onPacketSend(Object packet) {}

    @Override
    public void onPacketReceive(Object packet) {}

    @Override
    public void onAttack(Entity target) {}
}
