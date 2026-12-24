package me.haiku.client.module.modules.render;

import me.haiku.client.event.events.EventRender2D;
import me.haiku.client.event.events.EventRender3D;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import me.haiku.client.setting.BooleanSetting;
import me.haiku.client.setting.ColorSetting;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.opengl.GL11;

import java.awt.Color;

public class StorageESP extends Module {
    private final ColorSetting chestColor = new ColorSetting("Chest Color", new Color(255, 215, 0), false);
    private final ColorSetting shulkerColor = new ColorSetting("Shulker Color", new Color(255, 0, 255), false);

    public StorageESP() {
        super("StorageESP", "ESP for storage blocks", Category.RENDER);
        addSetting(chestColor);
        addSetting(shulkerColor);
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
    public void onRender3D(float partialTicks) {
        if (mc.theWorld == null) return;
        GL11.glPushMatrix();
        GL11.glEnable(GL11.GL_BLEND);
        GL11.glDisable(GL11.GL_TEXTURE_2D);
        GL11.glDisable(GL11.GL_DEPTH_TEST);
        for (Object o : mc.theWorld.loadedEntityList) {
            // Storage blocks handled via block rendering in 1.8
        }
        GL11.glEnable(GL11.GL_TEXTURE_2D);
        GL11.glEnable(GL11.GL_DEPTH_TEST);
        GL11.glDisable(GL11.GL_BLEND);
        GL11.glPopMatrix();
    }

    @Override
    public void onPacketSend(Object packet) {}

    @Override
    public void onPacketReceive(Object packet) {}

    @Override
    public void onAttack(EntityLivingBase target) {}
}
