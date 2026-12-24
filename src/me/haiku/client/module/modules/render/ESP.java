package me.haiku.client.module.modules.render;

import me.haiku.client.event.events.EventRender3D;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import me.haiku.client.setting.BooleanSetting;
import me.haiku.client.setting.ColorSetting;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.client.event.EntityViewRenderEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.lwjgl.opengl.GL11;

import java.awt.Color;

public class ESP extends Module {
    private final BooleanSetting box = new BooleanSetting("Box", true);
    private final BooleanSetting healthBar = new BooleanSetting("Health Bar", true);
    private final BooleanSetting nameTags = new BooleanSetting("Name Tags", true);
    private final ColorSetting espColor = new ColorSetting("Color", new Color(0, 229, 255), true);

    public ESP() {
        super("ESP", "Draws entity ESP", Category.RENDER);
        addSetting(box);
        addSetting(healthBar);
        addSetting(nameTags);
        addSetting(espColor);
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
        for (Object o : mc.theWorld.loadedEntityList) {
            if (!(o instanceof EntityLivingBase)) continue;
            EntityLivingBase e = (EntityLivingBase) o;
            if (e == mc.thePlayer || e.isDead || e.getHealth() <= 0) continue;
            double x = e.lastTickPosX + (e.posX - e.lastTickPosX) * partialTicks - mc.getRenderManager().renderPosX;
            double y = e.lastTickPosY + (e.posY - e.lastTickPosY) * partialTicks - mc.getRenderManager().renderPosY;
            double z = e.lastTickPosZ + (e.posZ - e.lastTickPosZ) * partialTicks - mc.getRenderManager().renderPosZ;
            if (box.getValue()) {
                GL11.glPushMatrix();
                GL11.glEnable(GL11.GL_BLEND);
                GL11.glDisable(GL11.GL_TEXTURE_2D);
                GL11.glDisable(GL11.GL_DEPTH_TEST);
                GL11.glColor4f(espColor.getValue().getRed() / 255f, espColor.getValue().getGreen() / 255f,
                        espColor.getValue().getBlue() / 255f, 0.5f);
                GL11.glBegin(GL11.GL_LINE_LOOP);
                GL11.glVertex3d(x - 0.3, y - 0.2, z - 0.3);
                GL11.glVertex3d(x + 0.3, y - 0.2, z - 0.3);
                GL11.glVertex3d(x + 0.3, y - 0.2, z + 0.3);
                GL11.glVertex3d(x - 0.3, y - 0.2, z + 0.3);
                GL11.glEnd();
                GL11.glEnable(GL11.GL_TEXTURE_2D);
                GL11.glEnable(GL11.GL_DEPTH_TEST);
                GL11.glDisable(GL11.GL_BLEND);
                GL11.glPopMatrix();
            }
        }
    }

    @Override
    public void onPacketSend(Object packet) {}

    @Override
    public void onPacketReceive(Object packet) {}

    @Override
    public void onAttack(Entity target) {}

    @SubscribeEvent
    public void onFog(EntityViewRenderEvent.FogDensity event) { event.setDensity(0.0f); }
}
