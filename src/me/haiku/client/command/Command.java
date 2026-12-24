package me.haiku.client.command;

import net.minecraft.client.Minecraft;

public abstract class Command {
    private final String name;
    private final String description;
    private final String syntax;

    public Command(String name, String description, String syntax) {
        this.name = name;
        this.description = description;
        this.syntax = syntax;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getSyntax() { return syntax; }

    public abstract void run(String[] args);

    protected void sendMessage(String message) {
        Minecraft.getMinecraft().thePlayer.addChatMessage(new net.minecraft.util.ChatComponentText(message));
    }
}
