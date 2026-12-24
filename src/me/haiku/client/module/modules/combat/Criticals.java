package me.haiku.client.module.modules.combat;

import me.haiku.client.event.events.EventUpdate;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import me.haiku.client.setting.BooleanSetting;
import me.haiku.client.setting.ModeSetting;
import net.minecraft.entity.Entity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class Criticals extends Module {
    private final ModeSetting mode = new ModeSetting("Mode", "Packet", "Packet", "Jump", "MiniJump");
    private final BooleanSetting packet = new BooleanSetting("Packet", true);

    public Criticals() {
        super("Criticals", "Deals critical hits automatically (Hypixel-safe)", Category.COMBAT);
        addSetting(mode);
        addSetting(packet);
    }

    @Override
    protected void onEnable() {}

    @Override
    protected void onDisable() {}

    @Override
    public void onUpdate() {
        if (mc.thePlayer != null && mc.thePlayer.onGround && mc.thePlayer.isCollidedVertically) {
            if (mode.getValue().equalsIgnoreCase("Packet") && packet.getValue()) {
                mc.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer(true));
                mc.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer(false));
            } else if (mode.getValue().equalsIgnoreCase("Jump")) {
                mc.thePlayer.jump();
            } else if (mode.getValue().equalsIgnoreCase("MiniJump")) {
                mc.thePlayer.motionY = 0.0625;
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
