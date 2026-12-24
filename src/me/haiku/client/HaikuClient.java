package me.haiku.client;

import me.haiku.client.command.CommandManager;
import me.haiku.client.config.ConfigManager;
import me.haiku.client.event.EventBus;
import me.haiku.client.friend.FriendManager;
import me.haiku.client.module.ModuleManager;
import me.haiku.client.notification.NotificationManager;
import me.haiku.client.util.KeyBindManager;
import me.haiku.client.util.RotationManager;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@Mod(modid = "haiku", name = "Haiku Client", version = "1.0.0", acceptedMinecraftVersions = "1.8.9")
public class HaikuClient {
    public static final String NAME = "Haiku Client";
    public static final String VERSION = "1.0.0";
    public static HaikuClient INSTANCE;

    public EventBus eventBus;
    public ModuleManager moduleManager;
    public CommandManager commandManager;
    public ConfigManager configManager;
    public FriendManager friendManager;
    public NotificationManager notificationManager;
    public RotationManager rotationManager;
    public KeyBindManager keyBindManager;

    public HaikuClient() {
        INSTANCE = this;
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        eventBus = new EventBus();
        moduleManager = new ModuleManager();
        commandManager = new CommandManager();
        configManager = new ConfigManager();
        friendManager = new FriendManager();
        notificationManager = new NotificationManager();
        rotationManager = new RotationManager();
        keyBindManager = new KeyBindManager();

        MinecraftForge.EVENT_BUS.register(this);
        MinecraftForge.EVENT_BUS.register(keyBindManager);
        moduleManager.init();
        commandManager.init();
        configManager.load();
        keyBindManager.loadModuleKeybinds();
    }
}
