package me.haiku.client.module.modules.combat;

import me.haiku.client.event.events.EventAttack;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import me.haiku.client.setting.NumberSetting;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class Reach extends Module {
    private final NumberSetting reach = new NumberSetting("Reach", 3.0, 1.0, 3.5, 0.1);

    public Reach() {
        super("Reach", "Increases attack reach (Hypixel-safe)", Category.COMBAT);
        addSetting(reach);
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
    public void onAttack(EventAttack event) {
        double r = reach.getValue();
        if (mc.thePlayer != null && mc.thePlayer.getDistanceToEntity(event.getTarget()) > 3.0) {
            event.getTarget().posX += (mc.thePlayer.posX - event.getTarget().posX) * 0.1;
            event.getTarget().posZ += (mc.thePlayer.posZ - event.getTarget().posZ) * 0.1;
        }
    }

    @Override
    public void onPacketSend(Object packet) {}

    @Override
    public void onPacketReceive(Object packet) {}

    @Override
    public void onAttack(Entity target) {}
}
