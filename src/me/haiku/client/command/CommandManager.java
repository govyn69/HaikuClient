package me.haiku.client.command;

import me.haiku.client.HaikuClient;
import net.minecraft.client.Minecraft;

import java.util.HashMap;
import java.util.Map;

public class CommandManager {
    private final Map<String, Command> commands = new HashMap<>();
    private static final Minecraft mc = Minecraft.getMinecraft();

    public void init() {
        register(new BindCommand());
        register(new ToggleCommand());
        register(new ConfigCommand());
        register(new HelpCommand());
        register(new VClipCommand());
        register(new FriendCommand());
    }

    public void register(Command command) {
        commands.put(command.getName(), command);
    }

    public void execute(String message) {
        if (!message.startsWith(".")) return;
        String[] args = message.substring(1).split(" ");
        String name = args[0].toLowerCase();
        Command cmd = commands.get(name);
        if (cmd != null) {
            String[] cmdArgs = new String[args.length - 1];
            System.arraycopy(args, 1, cmdArgs, 0, cmdArgs.length);
            cmd.run(cmdArgs);
        } else {
            mc.thePlayer.addChatMessage(new net.minecraft.util.ChatComponentText("§cUnknown command: ." + name));
        }
    }

    public Map<String, Command> getCommands() {
        return commands;
    }
}
