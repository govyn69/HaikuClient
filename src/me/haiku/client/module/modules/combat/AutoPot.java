package me.haiku.client.module.modules.combat;

import me.haiku.client.event.events.EventUpdate;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import me.haiku.client.setting.NumberSetting;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class AutoPot extends Module {
    private final NumberSetting health = new NumberSetting("Health", 10.0, 0.0, 20.0, 1.0);

    public AutoPot() {
        super("AutoPot", "Automatically uses potions", Category.COMBAT);
        addSetting(health);
    }

    @Override
    protected void onEnable() {}

    @Override
    protected void onDisable() {}

    @Override
    public void onUpdate() {
        if (mc.thePlayer != null && mc.thePlayer.getHealth() < health.getValue()) {
            mc.playerController.useItem(mc.thePlayer, mc.theWorld, mc.thePlayer.getHeldItem());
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
