package me.haiku.client.command;

import me.haiku.client.HaikuClient;

public class FriendCommand extends Command {
    public FriendCommand() {
        super("friend", "Manages friends", ".friend <add|remove|list> <name>");
    }

    @Override
    public void run(String[] args) {
        if (args.length < 1) {
            sendMessage("§cUsage: .friend <add|remove|list> <name>");
            return;
        }
        if (args[0].equalsIgnoreCase("add") && args.length > 1) {
            HaikuClient.INSTANCE.friendManager.addFriend(args[1]);
            sendMessage("§aAdded friend: " + args[1]);
        } else if (args[0].equalsIgnoreCase("remove") && args.length > 1) {
            HaikuClient.INSTANCE.friendManager.removeFriend(args[1]);
            sendMessage("§aRemoved friend: " + args[1]);
        } else if (args[0].equalsIgnoreCase("list")) {
            sendMessage("§aFriends: " + HaikuClient.INSTANCE.friendManager.getFriends());
        } else {
            sendMessage("§cUsage: .friend <add|remove|list> <name>");
        }
    }
}
