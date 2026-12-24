package me.haiku.client.module.modules.render;

import me.haiku.client.event.events.EventRender2D;
import me.haiku.client.event.events.EventRender3D;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import me.haiku.client.setting.BooleanSetting;
import me.haiku.client.setting.ColorSetting;
import net.minecraft.client.gui.ScaledResolution;

import java.awt.Color;

public class ArrayList extends Module {
    private final BooleanSetting rainbow = new BooleanSetting("Rainbow", false);
    private final BooleanSetting rightSide = new BooleanSetting("Right Side", false);

    public ArrayList() {
        super("ArrayList", "Draws enabled modules list", Category.RENDER);
        addSetting(rainbow);
        addSetting(rightSide);
    }

    @Override
    protected void onEnable() {}

    @Override
    protected void onDisable() {}

    @Override
    public void onUpdate() {}

    @Override
    public void onRender2D(float partialTicks) {
        ScaledResolution res = new ScaledResolution(mc);
        int x = rightSide.getValue() ? res.getScaledWidth() - 100 : 5;
        int y = 20;
        for (Module mod : HaikuClient.INSTANCE.moduleManager.getModules()) {
            if (mod.isEnabled()) {
                int color = rainbow.getValue() ? getRainbowColor() : new Color(255, 215, 0).getRGB();
                mc.fontRendererObj.drawStringWithShadow(mod.getName(), x, y, color | 0xFF000000);
                y += 10;
            }
        }
    }

    private int getRainbowColor() {
        float hue = (System.currentTimeMillis() % 2000) / 2000f;
        return Color.HSBtoRGB(hue, 1f, 1f) | 0xFF000000;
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
