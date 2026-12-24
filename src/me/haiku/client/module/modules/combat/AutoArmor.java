package me.haiku.client.module.modules.combat;

import me.haiku.client.event.events.EventUpdate;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class AutoArmor extends Module {
    public AutoArmor() {
        super("AutoArmor", "Automatically equips best armor", Category.COMBAT);
    }

    @Override
    protected void onEnable() {}

    @Override
    protected void onDisable() {}

    @Override
    public void onUpdate() {
        if (mc.thePlayer == null || mc.thePlayer.inventory == null) return;
        for (int i = 9; i < 45; i++) {
            if (mc.thePlayer.inventory.getStackInSlot(i) != null &&
                mc.thePlayer.inventory.getStackInSlot(i).getItem() != null &&
                mc.thePlayer.inventory.getStackInSlot(i).getItem().toString().contains("armor")) {
                mc.playerController.windowClick(0, i, 0, 0, mc.thePlayer);
            }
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
