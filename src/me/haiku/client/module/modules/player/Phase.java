package me.haiku.client.module.modules.player;

import me.haiku.client.event.events.EventMotion;
import me.haiku.client.event.events.EventUpdate;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import me.haiku.client.setting.BooleanSetting;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class Phase extends Module {
    private final BooleanSetting throughBlocks = new BooleanSetting("Through Blocks", true);
    private final BooleanSetting throughEntities = new BooleanSetting("Through Entities", true);

    public Phase() {
        super("Phase", "Allows movement through blocks and entities", Category.PLAYER);
        addSetting(throughBlocks);
        addSetting(throughEntities);
    }

    @Override
    protected void onEnable() {}

    @Override
    protected void onDisable() {}

    @Override
    public void onUpdate() {
        if (mc.thePlayer == null) return;
        if (throughBlocks.getValue()) mc.thePlayer.noClip = true;
        if (throughEntities.getValue()) {
            mc.thePlayer.collidedHorizontally = false;
            mc.thePlayer.collidedVertically = false;
        }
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
