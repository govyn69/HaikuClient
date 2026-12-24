package me.haiku.client.module.modules.combat;

import me.haiku.client.event.events.EventUpdate;
import me.haiku.client.module.Category;
import me.haiku.client.module.Module;
import me.haiku.client.setting.BooleanSetting;
import me.haiku.client.setting.ModeSetting;
import me.haiku.client.setting.NumberSetting;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class AutoClicker extends Module {
    private final ModeSetting button = new ModeSetting("Button", "Left", "Left", "Right", "Both");
    private final NumberSetting cps = new NumberSetting("CPS", 10.0, 1.0, 14.0, 1.0);
    private final BooleanSetting random = new BooleanSetting("Randomize", false);
    private int clickDelay;
    private int ticks;

    public AutoClicker() {
        super("AutoClicker", "Automatically clicks (Hypixel-safe)", Category.COMBAT);
        addSetting(button);
        addSetting(cps);
        addSetting(random);
    }

    @Override
    protected void onEnable() {
        clickDelay = 0;
        ticks = 0;
    }

    @Override
    protected void onDisable() {}

    @Override
    public void onUpdate() {
        ticks++;
        if (clickDelay > 0) clickDelay--;
        if (clickDelay <= 0 && mc.thePlayer != null) {
            String b = button.getValue();
            if (b.equalsIgnoreCase("Left") || b.equalsIgnoreCase("Both")) {
                mc.rightClickDelayTimer = 0;
                mc.thePlayer.swingItem();
            }
            if (b.equalsIgnoreCase("Right") || b.equalsIgnoreCase("Both")) {
                mc.rightClickDelayTimer = 0;
            }
            double c = cps.getValue();
            if (random.getValue()) c *= (0.85 + Math.random() * 0.3);
            clickDelay = (int) (20.0 / c);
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
