package me.haiku.client.module.modules.movement;

import me.haiku.client.event.events.EventMotion;
import me.haiku.client.event.events.EventUpdate;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import me.haiku.client.setting.NumberSetting;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class LongJump extends Module {
    private final NumberSetting boost = new NumberSetting("Boost", 0.5, 0.1, 2.0, 0.1);

    public LongJump() {
        super("LongJump", "Increases jump distance", Category.MOVEMENT);
        addSetting(boost);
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
        if (mc.thePlayer == null || !mc.thePlayer.onGround) return;
        mc.thePlayer.motionX *= boost.getValue();
        mc.thePlayer.motionZ *= boost.getValue();
    }

    @Override
    public void onPacketSend(Object packet) {}

    @Override
    public void onPacketReceive(Object packet) {}

    @Override
    public void onAttack(Entity target) {}
}
