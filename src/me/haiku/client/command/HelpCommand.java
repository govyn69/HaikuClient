package me.haiku.client.command;

import me.haiku.client.HaikuClient;

public class HelpCommand extends Command {
    public HelpCommand() {
        super("help", "Shows command list", ".help");
    }

    @Override
    public void run(String[] args) {
        sendMessage("§aHaiku Client Commands:");
        for (String name : HaikuClient.INSTANCE.commandManager.getCommands().keySet()) {
            Command cmd = HaikuClient.INSTANCE.commandManager.getCommands().get(name);
            sendMessage("§7." + name + " §f- " + cmd.getDescription());
        }
    }
}
