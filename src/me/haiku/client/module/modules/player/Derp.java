package me.haiku.client.module.modules.player;

import me.haiku.client.event.events.EventMotion;
import me.haiku.client.event.events.EventUpdate;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class Derp extends Module {
    public Derp() {
        super("Derp", "Derps your rotation", Category.PLAYER);
    }

    @Override
    protected void onEnable() {}

    @Override
    protected void onDisable() {}

    @Override
    public void onUpdate() {
        mc.thePlayer.rotationPitch = 90.0f;
    }

    @Override
    public void onRender2D(float partialTicks) {}

    @Override
    public void onRender3D(float partialTicks) {}

    @SubscribeEvent
    public void onMotion(EventMotion event) {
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
