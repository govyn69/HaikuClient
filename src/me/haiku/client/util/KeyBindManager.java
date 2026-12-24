package me.haiku.client.util;

import me.haiku.client.HaikuClient;
import me.haiku.client.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.InputUpdateEvent;
import net.minecraftforge.fml.client.event.InputEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.lwjgl.input.Keyboard;

import java.util.HashMap;
import java.util.Map;

public class KeyBindManager {
    private static final Minecraft mc = Minecraft.getMinecraft();
    private final Map<Integer, Module> keybinds = new HashMap<>();

    public KeyBindManager() {}

    public void registerKeybind(int key, Module module) {
        keybinds.put(key, module);
    }

    public void unregisterKeybind(int key) {
        keybinds.remove(key);
    }

    public Module getModuleForKey(int key) {
        return keybinds.get(key);
    }

    public void clear() {
        keybinds.clear();
    }

    public void loadModuleKeybinds() {
        for (Module mod : HaikuClient.INSTANCE.moduleManager.getModules()) {
            int key = mod.getKeybind();
            if (key != 0) {
                registerKeybind(key, mod);
            }
        }
    }

    @SubscribeEvent
    public void onKeyInput(InputEvent.KeyInputEvent event) {
        if (mc.currentScreen != null && !(mc.currentScreen instanceof me.haiku.client.gui.ClickGUI)) {
            return;
        }
        int key = Keyboard.getEventKey();
        if (Keyboard.getEventKeyState() && key != 0) {
            Module mod = keybinds.get(key);
            if (mod != null) {
                mod.toggle();
            }
        }
    }
}
