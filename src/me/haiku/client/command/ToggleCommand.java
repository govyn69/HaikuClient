package me.haiku.client.command;

import me.haiku.client.HaikuClient;
import me.haiku.client.module.Module;

public class ToggleCommand extends Command {
    public ToggleCommand() {
        super("toggle", "Toggles a module", ".toggle <module>");
    }

    @Override
    public void run(String[] args) {
        if (args.length < 1) {
            sendMessage("§cUsage: .toggle <module>");
            return;
        }
        Module mod = HaikuClient.INSTANCE.moduleManager.getModuleByName(args[0]);
        if (mod == null) {
            sendMessage("§cModule not found: " + args[0]);
            return;
        }
        mod.toggle();
        sendMessage("§a" + mod.getName() + " is now " + (mod.isEnabled() ? "§aenabled" : "§cdisabled"));
    }
}
