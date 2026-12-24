package me.haiku.client.module.modules.movement;

import me.haiku.client.event.events.EventUpdate;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import me.haiku.client.setting.BooleanSetting;
import me.haiku.client.setting.ModeSetting;
import me.haiku.client.setting.NumberSetting;
import me.haiku.client.util.RotationManager;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.MovingObjectPosition;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class Scaffold extends Module {
    private final ModeSetting mode = new ModeSetting("Mode", "Normal", "Normal", "Tower", "Expand");
    private final BooleanSetting swing = new BooleanSetting("Swing", true);
    private final BooleanSetting rotations = new BooleanSetting("Rotations", true);
    private final NumberSetting placeDelay = new NumberSetting("Place Delay", 0.0, 0.0, 10.0, 1.0);
    private int delayTicks;

    public Scaffold() {
        super("Scaffold", "Automatically places blocks under you", Category.MOVEMENT);
        addSetting(mode);
        addSetting(swing);
        addSetting(rotations);
        addSetting(placeDelay);
    }

    @Override
    protected void onEnable() {
        delayTicks = 0;
    }

    @Override
    protected void onDisable() {}

    @Override
    public void onUpdate() {
        if (delayTicks > 0) delayTicks--;
        if (mc.thePlayer == null || mc.thePlayer.onGround) return;
        if (mc.thePlayer.getHeldItem() == null) return;
        if (delayTicks > 0) return;

        int x = (int) mc.thePlayer.posX;
        int y = (int) (mc.thePlayer.posY - 0.5);
        int z = (int) mc.thePlayer.posZ;

        if (mode.getValue().equalsIgnoreCase("Tower")) {
            y = (int) (mc.thePlayer.posY - 1.0);
        } else if (mode.getValue().equalsIgnoreCase("Expand")) {
            x = (int) (mc.thePlayer.posX + mc.thePlayer.motionX);
            z = (int) (mc.thePlayer.posZ + mc.thePlayer.motionZ);
        }

        Block block = mc.theWorld.getBlockState(x, y, z).getBlock();
        if (block == Blocks.air || block == Blocks.water || block == Blocks.lava) {
            if (rotations.getValue()) {
                RotationManager.setRotations(mc.thePlayer.rotationYaw, mc.thePlayer.rotationPitch);
            }
            if (swing.getValue()) mc.thePlayer.swingItem();
            mc.playerController.onPlayerRightClick(mc.thePlayer, mc.theWorld, mc.thePlayer.getHeldItem(),
                new MovingObjectPosition(MovingObjectPosition.MovingObjectType.BLOCK, x, y, z, null), mc.thePlayer.getLook(1.0f));
            delayTicks = (int) placeDelay.getValue();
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
