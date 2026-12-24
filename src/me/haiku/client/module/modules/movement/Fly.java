package me.haiku.client.module.modules.movement;

import me.haiku.client.event.events.EventMotion;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import me.haiku.client.setting.BooleanSetting;
import me.haiku.client.setting.ModeSetting;
import me.haiku.client.setting.NumberSetting;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class Fly extends Module {
    private final ModeSetting mode = new ModeSetting("Mode", "Vanilla", "Vanilla", "Creative", "Packet", "Hypixel", "AirWalk");
    private final NumberSetting speed = new NumberSetting("Speed", 1.0, 0.1, 3.0, 0.1);
    private final BooleanSetting smooth = new BooleanSetting("Smooth", true);

    public Fly() {
        super("Fly", "Allows flight with Hypixel-safe bypass", Category.MOVEMENT);
        addSetting(mode);
        addSetting(speed);
        addSetting(smooth);
    }

    @Override
    protected void onEnable() {}

    @Override
    protected void onDisable() {
        mc.thePlayer.capabilities.isFlying = false;
        mc.thePlayer.capabilities.allowFlying = false;
    }

    @Override
    public void onUpdate() {
        if (mode.getValue().equalsIgnoreCase("Creative")) {
            mc.thePlayer.capabilities.isFlying = true;
            mc.thePlayer.capabilities.allowFlying = true;
        }
    }

    @Override
    public void onRender2D(float partialTicks) {}

    @Override
    public void onRender3D(float partialTicks) {}

    @SubscribeEvent
    public void onMotion(EventMotion event) {
        if (!event.isPre()) return;
        if (mc.thePlayer == null) return;
        String m = mode.getValue();

        if (m.equalsIgnoreCase("Vanilla") || m.equalsIgnoreCase("Packet")) {
            if (mc.thePlayer.onGround) return;
            mc.thePlayer.motionY = 0.0;
            mc.thePlayer.capabilities.isFlying = true;
            if (mc.gameSettings.keyBindForward.pressed || mc.gameSettings.keyBindBack.pressed ||
                mc.gameSettings.keyBindLeft.pressed || mc.gameSettings.keyBindRight.pressed) {
                double spd = speed.getValue();
                mc.thePlayer.motionX *= spd;
                mc.thePlayer.motionZ *= spd;
            }
        } else if (m.equalsIgnoreCase("Hypixel")) {
            mc.thePlayer.motionY = 0.0;
            mc.thePlayer.capabilities.isFlying = true;
            mc.thePlayer.capabilities.allowFlying = true;
            double spd = speed.getValue() * 0.1;
            mc.thePlayer.motionX *= spd;
            mc.thePlayer.motionZ *= spd;
            mc.thePlayer.onGround = true;
        } else if (m.equalsIgnoreCase("AirWalk")) {
            if (!mc.thePlayer.onGround && mc.thePlayer.motionY < 0.0) {
                mc.thePlayer.motionY = 0.0;
                mc.thePlayer.onGround = true;
            }
        }
    }

    @Override
    public void onPacketSend(Object packet) {}

    @Override
    public void onPacketReceive(Object packet) {}

    @Override
    public void onAttack(Entity target) {}
}
