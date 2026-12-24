package me.haiku.client.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import me.haiku.client.HaikuClient;
import me.haiku.client.module.Module;
import me.haiku.client.setting.Setting;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;

public class ConfigManager {
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private final Path configDir = Paths.get(System.getProperty("user.home"), ".haiku");
    private final Path configFile = configDir.resolve("config.json");

    public void load() {
        try {
            if (!Files.exists(configFile)) return;
            String json = new String(Files.readAllBytes(configFile));
            JsonObject root = new JsonParser().parse(json).getAsJsonObject();
            if (root.has("modules")) {
                JsonObject modules = root.getAsJsonObject("modules");
                for (Map.Entry<String, com.google.gson.JsonElement> entry : modules.entrySet()) {
                    Module mod = HaikuClient.INSTANCE.moduleManager.getModuleByName(entry.getKey());
                    if (mod == null) continue;
                    JsonObject modObj = entry.getValue().getAsJsonObject();
                    if (modObj.has("enabled")) mod.setEnabled(modObj.get("enabled").getAsBoolean());
                    if (modObj.has("keybind")) mod.setKeybind(modObj.get("keybind").getAsInt());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void save() {
        try {
            Files.createDirectories(configDir);
            JsonObject root = new JsonObject();
            JsonObject modules = new JsonObject();
            for (Module mod : HaikuClient.INSTANCE.moduleManager.getModules()) {
                JsonObject modObj = new JsonObject();
                modObj.addProperty("enabled", mod.isEnabled());
                modObj.addProperty("keybind", mod.getKeybind());
                JsonObject settings = new JsonObject();
                for (Setting<?> s : mod.getSettings()) {
                    settings.addProperty(s.getName(), String.valueOf(s.getValue()));
                }
                modObj.add("settings", settings);
                modules.add(mod.getName(), modObj);
            }
            root.add("modules", modules);
            Files.write(configFile, gson.toJson(root).getBytes());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
