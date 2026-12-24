package me.haiku.client.module.modules.movement;

import me.haiku.client.event.events.EventMotion;
import me.haiku.client.event.events.EventUpdate;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import me.haiku.client.setting.BooleanSetting;
import me.haiku.client.setting.ModeSetting;
import me.haiku.client.setting.NumberSetting;
import me.haiku.client.util.RotationManager;
import net.minecraft.entity.Entity;
import net.minecraftforge.client.event.InputUpdateEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class Speed extends Module {
    private final ModeSetting mode = new ModeSetting("Mode", "Vanilla", "Vanilla", "BHop", "OnGround", "Mineplex", "Hypixel", "NCP");
    private final NumberSetting speed = new NumberSetting("Speed", 1.0, 0.1, 3.0, 0.1);
    private final BooleanSetting timerSync = new BooleanSetting("Timer Sync", false);
    private double moveSpeed;
    private int ticks;
    private boolean wasSprinting;

    public Speed() {
        super("Speed", "Increases movement speed with Hypixel-safe bypass", Category.MOVEMENT);
        addSetting(mode);
        addSetting(speed);
        addSetting(timerSync);
    }

    @Override
    protected void onEnable() {
        moveSpeed = mc.thePlayer.moveSpeed;
        ticks = 0;
        wasSprinting = false;
    }

    @Override
    protected void onDisable() {
        moveSpeed = mc.thePlayer.moveSpeed;
        mc.timer.timerSpeed = 1.0f;
    }

    @Override
    public void onUpdate() {
        ticks++;
        if (timerSync.getValue()) {
            mc.timer.timerSpeed = 1.0f + (float) ((speed.getValue() - 1.0) * 0.1);
        }
    }

    @Override
    public void onRender2D(float partialTicks) {}

    @Override
    public void onRender3D(float partialTicks) {}

    @SubscribeEvent
    public void onMotion(EventMotion event) {
        if (!event.isPre()) return;
        if (mc.thePlayer == null || mc.thePlayer.isDead) return;
        if (mc.gameSettings.keyBindForward.pressed || mc.gameSettings.keyBindBack.pressed ||
            mc.gameSettings.keyBindLeft.pressed || mc.gameSettings.keyBindRight.pressed) {

            double boost = speed.getValue();
            String m = mode.getValue();

            if (m.equalsIgnoreCase("Vanilla")) {
                mc.thePlayer.speedInAir = 0.02f * (float) boost;
            } else if (m.equalsIgnoreCase("BHop")) {
                if (mc.thePlayer.onGround) {
                    mc.thePlayer.motionY = 0.42;
                    mc.thePlayer.jumpMovementFactor = (float) (boost * 0.2);
                }
            } else if (m.equalsIgnoreCase("OnGround")) {
                if (mc.thePlayer.onGround) {
                    mc.thePlayer.motionX *= boost;
                    mc.thePlayer.motionZ *= boost;
                }
            } else if (m.equalsIgnoreCase("Mineplex")) {
                mc.thePlayer.speedInAir = 0.02f * (float) boost;
                if (mc.thePlayer.onGround) mc.thePlayer.motionY = 0.42;
            } else if (m.equalsIgnoreCase("Hypixel")) {
                double forward = mc.thePlayer.movementInput.moveForward;
                double strafe = mc.thePlayer.movementInput.moveStrafe;
                float yaw = mc.thePlayer.rotationYaw;
                if (forward == 0.0 && strafe == 0.0) {
                    mc.thePlayer.motionX = 0.0;
                    mc.thePlayer.motionZ = 0.0;
                } else {
                    if (forward != 0.0) {
                        if (strafe > 0.0) yaw += (forward > 0.0 ? -45 : 45);
                        else if (strafe < 0.0) yaw += (forward > 0.0 ? -135 : 135);
                        strafe = 0.0;
                    }
                    if (forward > 0.0) forward = 1.0;
                    else if (forward < 0.0) forward = -1.0;
                    double mx = forward * boost * 0.25 * Math.cos(Math.toRadians(yaw + 90)) +
                             strafe * boost * 0.25 * Math.sin(Math.toRadians(yaw + 90));
                    double mz = forward * boost * 0.25 * Math.sin(Math.toRadians(yaw + 90)) -
                             strafe * boost * 0.25 * Math.cos(Math.toRadians(yaw + 90));
                    mc.thePlayer.motionX = mx;
                    mc.thePlayer.motionZ = mz;
                }
                if (mc.thePlayer.onGround && mc.thePlayer.motionY < 0.1) {
                    mc.thePlayer.motionY = 0.42;
                }
            } else if (m.equalsIgnoreCase("NCP")) {
                mc.thePlayer.speedInAir = 0.02f * (float) boost;
                if (mc.thePlayer.onGround) {
                    mc.thePlayer.motionY = 0.42;
                    mc.thePlayer.motionX *= 1.1;
                    mc.thePlayer.motionZ *= 1.1;
                }
            }
        }
    }

    @SubscribeEvent
    public void onInput(InputUpdateEvent event) {
        if (!isEnabled()) return;
        if (mode.getValue().equalsIgnoreCase("Hypixel")) {
            event.setMovementInput(mc.thePlayer.movementInput);
        }
    }

    @Override
    public void onPacketSend(Object packet) {}

    @Override
    public void onPacketReceive(Object packet) {}

    @Override
    public void onAttack(Entity target) {}
}
