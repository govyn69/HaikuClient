package me.haiku.client.module.modules.combat;

import me.haiku.client.event.events.EventMotion;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import me.haiku.client.setting.NumberSetting;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class TargetStrafe extends Module {
    private final NumberSetting distance = new NumberSetting("Distance", 3.0, 1.0, 6.0, 0.1);
    private final NumberSetting speed = new NumberSetting("Speed", 0.5, 0.1, 2.0, 0.1);

    public TargetStrafe() {
        super("TargetStrafe", "Strafes around target", Category.COMBAT);
        addSetting(distance);
        addSetting(speed);
    }

    @Override
    protected void onEnable() {}

    @Override
    protected void onDisable() {}

    @Override
    public void onUpdate() {}

    @Override
    public void onRender2D(float partialTicks) {}

    @Override
    public void onRender3D(float partialTicks) {}

    @SubscribeEvent
    public void onMotion(EventMotion event) {
        if (!event.isPre()) return;
        if (mc.thePlayer == null) return;
        double d = distance.getValue();
        double s = speed.getValue();
        mc.thePlayer.motionX = Math.sin(mc.thePlayer.ticksExisted / 10.0) * s;
        mc.thePlayer.motionZ = Math.cos(mc.thePlayer.ticksExisted / 10.0) * s;
    }

    @Override
    public void onPacketSend(Object packet) {}

    @Override
    public void onPacketReceive(Object packet) {}

    @Override
    public void onAttack(Entity target) {}
}
