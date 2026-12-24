package me.haiku.client.util;

import me.haiku.client.HaikuClient;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class RotationManager {
    private static final Minecraft mc = Minecraft.getMinecraft();

    public static float[] getRotations(Entity target) {
        double diffX = target.posX - mc.thePlayer.posX;
        double diffZ = target.posZ - mc.thePlayer.posZ;
        double diffY = target.posY + target.getEyeHeight() - (mc.thePlayer.posY + mc.thePlayer.getEyeHeight());
        double dist = MathHelper.sqrt_double(diffX * diffX + diffZ * diffZ);
        float yaw = (float) (Math.toDegrees(Math.atan2(diffZ, diffX)) - 90.0);
        float pitch = (float) (-Math.toDegrees(Math.atan2(diffY, dist)));
        return new float[]{normalizeYaw(yaw), normalizePitch(pitch)};
    }

    public static float normalizeYaw(float yaw) {
        while (yaw < -180) yaw += 360;
        while (yaw > 180) yaw -= 360;
        return yaw;
    }

    public static float normalizePitch(float pitch) {
        return Math.max(-90, Math.min(90, pitch));
    }

    public static void setRotations(float yaw, float pitch) {
        mc.thePlayer.rotationYaw = yaw;
        mc.thePlayer.rotationPitch = pitch;
    }
}
