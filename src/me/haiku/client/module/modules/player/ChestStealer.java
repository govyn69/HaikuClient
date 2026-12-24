package me.haiku.client.module.modules.player;

import me.haiku.client.event.events.EventUpdate;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class ChestStealer extends Module {
    public ChestStealer() {
        super("ChestStealer", "Steals items from chests", Category.PLAYER);
    }

    @Override
    protected void onEnable() {}

    @Override
    protected void onDisable() {}

    @Override
    public void onUpdate() {
        if (mc.thePlayer != null && mc.thePlayer.openContainer != null) {
            mc.playerController.windowClick(0, 0, 0, 0, mc.thePlayer);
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
