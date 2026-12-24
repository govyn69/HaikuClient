package me.haiku.client.command;

import me.haiku.client.HaikuClient;

public class ConfigCommand extends Command {
    public ConfigCommand() {
        super("config", "Saves or loads config", ".config <save|load>");
    }

    @Override
    public void run(String[] args) {
        if (args.length < 1) {
            sendMessage("§cUsage: .config <save|load>");
            return;
        }
        if (args[0].equalsIgnoreCase("save")) {
            HaikuClient.INSTANCE.configManager.save();
            sendMessage("§aConfig saved.");
        } else if (args[0].equalsIgnoreCase("load")) {
            HaikuClient.INSTANCE.configManager.load();
            sendMessage("§aConfig loaded.");
        } else {
            sendMessage("§cUsage: .config <save|load>");
        }
    }
}
