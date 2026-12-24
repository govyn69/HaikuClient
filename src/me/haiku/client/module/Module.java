package me.haiku.client.module;

import me.haiku.client.HaikuClient;
import me.haiku.client.setting.Setting;
import net.minecraft.entity.Entity;
import net.minecraftforge.common.MinecraftForge;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class Module {
    private final String name;
    private final String description;
    private final Category category;
    private final List<Setting<?>> settings = new CopyOnWriteArrayList<>();
    private boolean enabled;
    private int keybind;

    public Module(String name, String description, Category category) {
        this.name = name;
        this.description = description;
        this.category = category;
        this.enabled = false;
        this.keybind = 0;
    }

    public void addSetting(Setting<?> setting) {
        settings.add(setting);
    }

    @SuppressWarnings("unchecked")
    public <T> T getSettingValue(String name) {
        for (Setting<?> s : settings) {
            if (s.getName().equalsIgnoreCase(name)) {
                return (T) s.getValue();
            }
        }
        return null;
    }

    public List<Setting<?>> getSettings() {
        return settings;
    }

    public Setting<?> getSetting(String name) {
        for (Setting<?> s : settings) {
            if (s.getName().equalsIgnoreCase(name)) {
                return s;
            }
        }
        return null;
    }

    public void toggle() {
        setEnabled(!enabled);
    }

    public void setEnabled(boolean enabled) {
        if (this.enabled == enabled) return;
        this.enabled = enabled;
        if (enabled) {
            MinecraftForge.EVENT_BUS.register(this);
            HaikuClient.INSTANCE.eventBus.register(this);
            onEnable();
        } else {
            MinecraftForge.EVENT_BUS.unregister(this);
            HaikuClient.INSTANCE.eventBus.unregister(this);
            onDisable();
        }
    }

    public boolean isEnabled() {
        return enabled;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Category getCategory() {
        return category;
    }

    public int getKeybind() {
        return keybind;
    }

    public void setKeybind(int keybind) {
        this.keybind = keybind;
    }

    protected abstract void onEnable();
    protected abstract void onDisable();
    public abstract void onUpdate();
    public abstract void onRender2D(float partialTicks);
    public abstract void onRender3D(float partialTicks);
    public abstract void onPacketSend(Object packet);
    public abstract void onPacketReceive(Object packet);
    public abstract void onAttack(Entity target);
}
