package me.haiku.client.module.modules.world;

import me.haiku.client.event.events.EventUpdate;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class Nuker extends Module {
    public Nuker() {
        super("Nuker", "Breaks blocks around you", Category.WORLD);
    }

    @Override
    protected void onEnable() {}

    @Override
    protected void onDisable() {}

    @Override
    public void onUpdate() {
        if (mc.thePlayer == null) return;
        int range = 4;
        for (int x = -range; x <= range; x++) {
            for (int y = -range; y <= range; y++) {
                for (int z = -range; z <= range; z++) {
                    Block block = mc.theWorld.getBlockState(mc.thePlayer.getPosition().add(x, y, z)).getBlock();
                    if (block != Blocks.air && block != Blocks.bedrock) {
                        mc.playerController.clickBlock(mc.thePlayer.getPosition().add(x, y, z), 0);
                    }
                }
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
    public void onAttack(EntityLivingBase target) {}
}
