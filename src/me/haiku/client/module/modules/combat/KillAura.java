package me.haiku.client.module.modules.combat;

import me.haiku.client.HaikuClient;
import me.haiku.client.event.EventBus;
import me.haiku.client.event.events.EventAttack;
import me.haiku.client.event.events.EventUpdate;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import me.haiku.client.setting.BooleanSetting;
import me.haiku.client.setting.ModeSetting;
import me.haiku.client.setting.NumberSetting;
import me.haiku.client.util.RotationManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class KillAura extends Module {
    private final NumberSetting range = new NumberSetting("Range", 3.0, 1.0, 4.0, 0.1);
    private final NumberSetting cps = new NumberSetting("CPS", 11.0, 1.0, 14.0, 1.0);
    private final BooleanSetting rotations = new BooleanSetting("Rotations", true);
    private final BooleanSetting throughWalls = new BooleanSetting("Through Walls", false);
    private final BooleanSetting weaponOnly = new BooleanSetting("Weapon Only", true);
    private final ModeSetting targetMode = new ModeSetting("Target", "Closest", "Closest", "Furthest", "Random");
    private int attackDelay;
    private int ticks;
    private final Random random = new Random();

    public KillAura() {
        super("KillAura", "Automatically attacks nearby entities (Hypixel-safe bypass)", Category.COMBAT);
        addSetting(range);
        addSetting(cps);
        addSetting(rotations);
        addSetting(throughWalls);
        addSetting(weaponOnly);
        addSetting(targetMode);
    }

    @Override
    protected void onEnable() {
        attackDelay = 0;
        ticks = 0;
    }

    @Override
    protected void onDisable() {}

    @Override
    public void onUpdate() {
        ticks++;
        if (attackDelay > 0) attackDelay--;
        Entity target = getTarget();
        if (target != null && attackDelay <= 0) {
            if (rotations.getValue()) {
                float[] rot = RotationManager.getRotations(target);
                float currentYaw = mc.thePlayer.rotationYaw;
                float currentPitch = mc.thePlayer.rotationPitch;
                float newYaw = rot[0];
                float newPitch = rot[1];
                float yawDiff = Math.abs(RotationManager.normalizeYaw(newYaw - currentYaw));
                float pitchDiff = Math.abs(newPitch - currentPitch);
                float maxYaw = 10.0f;
                float maxPitch = 10.0f;
                if (yawDiff > maxYaw) {
                    newYaw = currentYaw + (newYaw > currentYaw ? maxYaw : -maxYaw);
                }
                if (pitchDiff > maxPitch) {
                    newPitch = currentPitch + (newPitch > currentPitch ? maxPitch : -maxPitch);
                }
                RotationManager.setRotations(newYaw, newPitch);
            }
            mc.thePlayer.swingItem();
            mc.thePlayer.sendQueue.addToSendQueue(new C02PacketUseEntity(target, C02PacketUseEntity.Action.ATTACK));
            mc.thePlayer.attackTargetEntityWithCurrentItem(target);
            attackDelay = (int) (20.0 / cps.getValue()) + random.nextInt(3);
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
    public void onAttack(EventAttack event) {
        Entity target = event.getTarget();
        if (isEnabled() && target != null && mc.thePlayer.getDistanceToEntity(target) <= range.getValue()) {
            event.setCancelled(true);
        }
    }

    private Entity getTarget() {
        double r = range.getValue();
        List<Entity> targets = new ArrayList<>();
        for (Object o : mc.theWorld.loadedEntityList) {
            if (!(o instanceof EntityLivingBase)) continue;
            EntityLivingBase e = (EntityLivingBase) o;
            if (e == mc.thePlayer) continue;
            if (e.isDead || e.getHealth() <= 0) continue;
            if (mc.thePlayer.getDistanceToEntity(e) > r) continue;
            if (weaponOnly.getValue() && !isWeapon(mc.thePlayer.getHeldItem())) continue;
            if (!throughWalls.getValue() && !mc.thePlayer.canEntityBeSeen(e)) continue;
            targets.add(e);
        }
        if (targets.isEmpty()) return null;
        String mode = targetMode.getValue();
        if (mode.equalsIgnoreCase("Furthest")) {
            Entity furthest = null;
            double maxDist = 0;
            for (Entity e : targets) {
                double d = mc.thePlayer.getDistanceToEntity(e);
                if (d > maxDist) {
                    maxDist = d;
                    furthest = e;
                }
            }
            return furthest;
        }
        if (mode.equalsIgnoreCase("Random")) {
            return targets.get(random.nextInt(targets.size()));
        }
        Entity closest = null;
        double minDist = Double.MAX_VALUE;
        for (Entity e : targets) {
            double d = mc.thePlayer.getDistanceToEntity(e);
            if (d < minDist) {
                minDist = d;
                closest = e;
            }
        }
        return closest;
    }

    private boolean isWeapon(Object item) {
        if (item == null) return false;
        String itemStr = item.toString().toLowerCase();
        return itemStr.contains("sword") || itemStr.contains("axe") ||
               itemStr.contains("pickaxe") || itemStr.contains("shovel") ||
               itemStr.contains("bow") || itemStr.contains("tool");
    }

    @Override
    public void onPacketSend(Object packet) {}

    @Override
    public void onPacketReceive(Object packet) {}

    @Override
    public void onAttack(Entity target) {}
}
