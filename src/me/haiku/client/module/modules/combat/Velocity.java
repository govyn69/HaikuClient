package me.haiku.client.module.modules.combat;

import me.haiku.client.event.events.EventUpdate;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import me.haiku.client.setting.NumberSetting;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class Velocity extends Module {
    private final NumberSetting horizontal = new NumberSetting("Horizontal", 0.0, 0.0, 50.0, 1.0);
    private final NumberSetting vertical = new NumberSetting("Vertical", 0.0, 0.0, 50.0, 1.0);

    public Velocity() {
        super("Velocity", "Reduces knockback taken (Hypixel-safe)", Category.COMBAT);
        addSetting(horizontal);
        addSetting(vertical);
    }

    @Override
    protected void onEnable() {}

    @Override
    protected void onDisable() {}

    @Override
    public void onUpdate() {
        if (mc.thePlayer != null) {
            double h = horizontal.getValue() / 100.0;
            double v = vertical.getValue() / 100.0;
            mc.thePlayer.motionX *= (1.0 - h);
            mc.thePlayer.motionZ *= (1.0 - h);
            mc.thePlayer.motionY *= (1.0 - v);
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

    @Override
    public void onPacketSend(Object packet) {}

    @Override
    public void onPacketReceive(Object packet) {}

    @Override
    public void onAttack(Entity target) {}
}
