package io.github.onegafchik.chatik.commands;

import io.github.onegafchik.chatik.Messenger;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import static org.bukkit.Bukkit.getServer;

public class MeCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) return true;

        if (args.length == 0) {
            sender.sendMessage(Messenger.getErrorMessage("errors.hasNotMessage"));
            return true;
        }

        String message = String.join(" ", args);
        getServer().broadcastMessage(Messenger.createMessageForPlayer("me", sender.getName(), message));
        return true;
    }
}
