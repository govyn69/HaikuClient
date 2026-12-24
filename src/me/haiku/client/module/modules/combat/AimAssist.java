package me.haiku.client.module.modules.combat;

import me.haiku.client.event.events.EventUpdate;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import me.haiku.client.setting.NumberSetting;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class AimAssist extends Module {
    private final NumberSetting fov = new NumberSetting("FOV", 60.0, 1.0, 180.0, 1.0);
    private final NumberSetting distance = new NumberSetting("Distance", 4.0, 1.0, 6.0, 0.1);
    private final NumberSetting smooth = new NumberSetting("Smooth", 5.0, 1.0, 20.0, 1.0);

    public AimAssist() {
        super("AimAssist", "Smoothly aims at nearby targets", Category.COMBAT);
        addSetting(fov);
        addSetting(distance);
        addSetting(smooth);
    }

    @Override
    protected void onEnable() {}

    @Override
    protected void onDisable() {}

    @Override
    public void onUpdate() {
        Entity target = getTarget();
        if (target != null) {
            float[] rot = RotationManager.getRotations(target);
            float currentYaw = mc.thePlayer.rotationYaw;
            float currentPitch = mc.thePlayer.rotationPitch;
            float newYaw = rot[0];
            float newPitch = rot[1];
            float yawDiff = RotationManager.normalizeYaw(newYaw - currentYaw);
            float pitchDiff = newPitch - currentPitch;
            float s = smooth.getValue().floatValue();
            currentYaw += yawDiff / s;
            currentPitch += pitchDiff / s;
            RotationManager.setRotations(currentYaw, currentPitch);
        }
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

    private Entity getTarget() {
        double r = distance.getValue();
        Entity closest = null;
        double minDist = Double.MAX_VALUE;
        for (Object o : mc.theWorld.loadedEntityList) {
            if (!(o instanceof net.minecraft.entity.EntityLivingBase)) continue;
            net.minecraft.entity.EntityLivingBase e = (net.minecraft.entity.EntityLivingBase) o;
            if (e == mc.thePlayer || e.isDead || e.getHealth() <= 0) continue;
            double d = mc.thePlayer.getDistanceToEntity(e);
            if (d > r || d > minDist) continue;
            minDist = d;
            closest = e;
        }
        return closest;
    }

    @Override
    public void onPacketSend(Object packet) {}

    @Override
    public void onPacketReceive(Object packet) {}

    @Override
    public void onAttack(Entity target) {}
}
