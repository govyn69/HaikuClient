package me.haiku.client.command;

import me.haiku.client.HaikuClient;
import me.haiku.client.module.Module;

public class BindCommand extends Command {
    public BindCommand() {
        super("bind", "Binds a key to a module", ".bind <module> <key>");
    }

    @Override
    public void run(String[] args) {
        if (args.length < 2) {
            sendMessage("§cUsage: .bind <module> <key>");
            return;
        }
        Module mod = HaikuClient.INSTANCE.moduleManager.getModuleByName(args[0]);
        if (mod == null) {
            sendMessage("§cModule not found: " + args[0]);
            return;
        }
        try {
            int key = Integer.parseInt(args[1]);
            mod.setKeybind(key);
            HaikuClient.INSTANCE.keyBindManager.registerKeybind(key, mod);
            sendMessage("§aBound " + mod.getName() + " to key " + key + " (" + org.lwjgl.input.Keyboard.getKeyName(key) + ")");
        } catch (NumberFormatException e) {
            sendMessage("§cInvalid key: " + args[1]);
        }
    }
}
