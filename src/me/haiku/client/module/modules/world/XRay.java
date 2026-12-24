package me.haiku.client.module.modules.world;

import me.haiku.client.event.events.EventRender3D;
import me.haiku.client.event.events.EventUpdate;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.client.event.EntityViewRenderEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class XRay extends Module {
    public XRay() {
        super("XRay", "Renders ores through walls", Category.WORLD);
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
    public void onFog(EntityViewRenderEvent.FogDensity event) { event.setDensity(0.0f); }

    @Override
    public void onPacketSend(Object packet) {}

    @Override
    public void onPacketReceive(Object packet) {}

    @Override
    public void onAttack(EntityLivingBase target) {}
}
