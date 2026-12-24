package me.haiku.client.module.modules.combat;

import me.haiku.client.event.events.EventUpdate;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import me.haiku.client.setting.BooleanSetting;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class AntiBot extends Module {
    private final BooleanSetting nameCheck = new BooleanSetting("Name Check", true);
    private final BooleanSetting uuidCheck = new BooleanSetting("UUID Check", true);
    private final BooleanSetting tabCheck = new BooleanSetting("Tab List Check", true);
    private final BooleanSetting pingCheck = new BooleanSetting("Ping Check", true);

    public AntiBot() {
        super("AntiBot", "Filters out bot entities", Category.COMBAT);
        addSetting(nameCheck);
        addSetting(uuidCheck);
        addSetting(tabCheck);
        addSetting(pingCheck);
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
