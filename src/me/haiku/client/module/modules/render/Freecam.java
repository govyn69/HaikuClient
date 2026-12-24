package me.haiku.client.module.modules.render;

import me.haiku.client.event.events.EventMotion;
import me.haiku.client.event.events.EventRender3D;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class Freecam extends Module {
    private double origX, origY, origZ;

    public Freecam() {
        super("Freecam", "Freecamera mode", Category.RENDER);
    }

    @Override
    protected void onEnable() {
        if (mc.thePlayer != null) {
            origX = mc.thePlayer.posX;
            origY = mc.thePlayer.posY;
            origZ = mc.thePlayer.posZ;
        }
    }

    @Override
    protected void onDisable() {
        if (mc.thePlayer != null) {
            mc.thePlayer.setPosition(origX, origY, origZ);
            mc.thePlayer.noClip = false;
        }
    }

    @Override
    public void onUpdate() {
        if (mc.thePlayer == null) return;
        mc.thePlayer.noClip = true;
        mc.thePlayer.motionX = 0;
        mc.thePlayer.motionY = 0;
        mc.thePlayer.motionZ = 0;
        if (mc.gameSettings.keyBindForward.pressed) mc.thePlayer.posZ -= 0.5;
        if (mc.gameSettings.keyBindBack.pressed) mc.thePlayer.posZ += 0.5;
        if (mc.gameSettings.keyBindLeft.pressed) mc.thePlayer.posX -= 0.5;
        if (mc.gameSettings.keyBindRight.pressed) mc.thePlayer.posX += 0.5;
    }

    @Override
    public void onRender2D(float partialTicks) {}

    @Override
    public void onRender3D(float partialTicks) {}

    @SubscribeEvent
    public void onMotion(EventMotion event) {
        if (!event.isPre()) return;
        if (mc.thePlayer != null) mc.thePlayer.noClip = true;
    }

    @Override
    public void onPacketSend(Object packet) {}

    @Override
    public void onPacketReceive(Object packet) {}

    @Override
    public void onAttack(EntityLivingBase target) {}
}
