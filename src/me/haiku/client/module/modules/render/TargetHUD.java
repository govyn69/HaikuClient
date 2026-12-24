package me.haiku.client.module.modules.render;

import me.haiku.client.event.events.EventRender2D;
import me.haiku.client.event.events.EventRender3D;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import me.haiku.client.setting.BooleanSetting;
import net.minecraft.client.gui.ScaledResolution;

public class TargetHUD extends Module {
    private final BooleanSetting enabled = new BooleanSetting("Enabled", true);

    public TargetHUD() {
        super("TargetHUD", "Shows current target info", Category.RENDER);
        addSetting(enabled);
    }

    @Override
    protected void onEnable() {}

    @Override
    protected void onDisable() {}

    @Override
    public void onUpdate() {}

    @Override
    public void onRender2D(float partialTicks) {
        if (mc.thePlayer == null) return;
        ScaledResolution res = new ScaledResolution(mc);
        mc.fontRendererObj.drawStringWithShadow("Target: None", res.getScaledWidth() / 2 - 50, res.getScaledHeight() / 2 - 50, 0xFFFFFFFF);
    }

    @Override
    public void onRender3D(float partialTicks) {}

    @Override
    public void onPacketSend(Object packet) {}

    @Override
    public void onPacketReceive(Object packet) {}

    @Override
    public void onAttack(EntityLivingBase target) {}
}
