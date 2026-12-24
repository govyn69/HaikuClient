package me.haiku.client.command;

import me.haiku.client.HaikuClient;

public class VClipCommand extends Command {
    public VClipCommand() {
        super("vclip", "Vertical clip", ".vclip <amount>");
    }

    @Override
    public void run(String[] args) {
        if (args.length < 1) {
            sendMessage("§cUsage: .vclip <amount>");
            return;
        }
        try {
            double amount = Double.parseDouble(args[0]);
            HaikuClient.INSTANCE.mc.thePlayer.setPosition(
                HaikuClient.INSTANCE.mc.thePlayer.posX,
                HaikuClient.INSTANCE.mc.thePlayer.posY + amount,
                HaikuClient.INSTANCE.mc.thePlayer.posZ
            );
            sendMessage("§aVClipped by " + amount);
        } catch (NumberFormatException e) {
            sendMessage("§cInvalid amount: " + args[0]);
        }
    }
}
