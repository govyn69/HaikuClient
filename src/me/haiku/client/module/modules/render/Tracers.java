package me.haiku.client.module.modules.render;

import me.haiku.client.event.events.EventRender2D;
import me.haiku.client.event.events.EventRender3D;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import me.haiku.client.setting.BooleanSetting;
import me.haiku.client.setting.ColorSetting;
import me.haiku.client.setting.Setting;
import me.haiku.client.setting.SettingType;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.opengl.GL11;

import java.awt.Color;

public class Tracers extends Module {
    private final ColorSetting tracerColor = new ColorSetting("Color", new Color(0, 229, 255), false);

    public Tracers() {
        super("Tracers", "Draws lines to entities", Category.RENDER);
        addSetting(tracerColor);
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
        GL11.glColor4f(tracerColor.getValue().getRed() / 255f, tracerColor.getValue().getGreen() / 255f,
                tracerColor.getValue().getBlue() / 255f, 0.5f);
        GL11.glBegin(GL11.GL_LINES);
        for (Object o : mc.theWorld.loadedEntityList) {
            if (!(o instanceof EntityLivingBase)) continue;
            EntityLivingBase e = (EntityLivingBase) o;
            if (e == mc.thePlayer || e.isDead || e.getHealth() <= 0) continue;
            double x = e.lastTickPosX + (e.posX - e.lastTickPosX) * partialTicks - mc.getRenderManager().renderPosX;
            double y = e.lastTickPosY + (e.posY - e.lastTickPosY) * partialTicks - mc.getRenderManager().renderPosY;
            double z = e.lastTickPosZ + (e.posZ - e.lastTickPosZ) * partialTicks - mc.getRenderManager().renderPosZ;
            GL11.glVertex3d(0, mc.thePlayer.getEyeHeight(), 0);
            GL11.glVertex3d(x, y, z);
        }
        GL11.glEnd();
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
    public void onAttack(Entity target) {}
}
