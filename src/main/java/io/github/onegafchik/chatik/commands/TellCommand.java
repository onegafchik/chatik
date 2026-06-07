package io.github.onegafchik.chatik.commands;

import io.github.onegafchik.chatik.Messenger;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import static org.bukkit.Bukkit.getServer;

public class TellCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) return true;

        if (args.length == 0) {
            sender.sendMessage(Messenger.getErrorMessage("errors.hasNotName"));
            return true;
        }

        if (args.length == 1) {
            sender.sendMessage(Messenger.getErrorMessage("errors.hasNotMessage"));
            return true;
        }

        String recipientName = args[0];
        if (recipientName.equals(sender.getName())) {
            sender.sendMessage(Messenger.getErrorMessage("errors.equalNames"));
            return true;
        }

        Player recipient = getServer().getPlayerExact(recipientName);
        if (recipient == null) {
            sender.sendMessage(Messenger.getErrorMessage("errors.notFound"));
            return true;
        }

        String message = String.join(" ", args);

        sender.sendMessage(Messenger.createMessageForPlayer("tell.senderMessage", recipientName, ""));
        recipient.spigot().sendMessage(Messenger.createClickableMessageForTell(sender.getName(),
                Messenger.createMessageForPlayer("tell.recipientMessage", sender.getName(), message)
        ));
        return true;
    }
}
