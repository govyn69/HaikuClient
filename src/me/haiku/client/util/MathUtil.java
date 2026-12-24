package me.haiku.client.util;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;

public class MathUtil {
    private static final Minecraft mc = Minecraft.getMinecraft();

    public static double getDistance(Entity entity) {
        return mc.thePlayer.getDistanceToEntity(entity);
    }

    public static float lerp(float a, float b, float f) {
        return a + (b - a) * f;
    }
}
