package me.haiku.client.module.modules.player;

import me.haiku.client.event.events.EventPacket;
import me.haiku.client.event.events.EventUpdate;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import me.haiku.client.setting.BooleanSetting;
import me.haiku.client.setting.ModeSetting;
import net.minecraft.entity.Entity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class NoFall extends Module {
    private final ModeSetting mode = new ModeSetting("Mode", "Packet", "Packet", "Spoof");
    private final BooleanSetting packet = new BooleanSetting("Packet", true);

    public NoFall() {
        super("NoFall", "Prevents fall damage", Category.PLAYER);
        addSetting(mode);
        addSetting(packet);
    }

    @Override
    protected void onEnable() {}

    @Override
    protected void onDisable() {}

    @Override
    public void onUpdate() {
        if (mc.thePlayer != null && mc.thePlayer.fallDistance > 3.0f) {
            if (mode.getValue().equalsIgnoreCase("Packet") && packet.getValue()) {
                mc.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer(true));
                mc.thePlayer.motionY = 0.0;
                mc.thePlayer.fallDistance = 0.0f;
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

    @SubscribeEvent
    public void onPacket(EventPacket event) {
        if (event.isOutgoing()) return;
        Object p = event.getPacket();
        if (p instanceof S08PacketPlayerPosLook) {
            event.setCancelled(true);
        }
    }

    @Override
    public void onPacketSend(Object packet) {}

    @Override
    public void onPacketReceive(Object packet) {}

    @Override
    public void onAttack(Entity target) {}
}
