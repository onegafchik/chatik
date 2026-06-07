package io.github.onegafchik.chatik.commands;

import io.github.onegafchik.chatik.Messenger;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Random;

import static org.bukkit.Bukkit.getServer;

public class TryCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) return true;

        if (args.length == 0) {
            sender.sendMessage(Messenger.getErrorMessage("errors.hasNotMessage"));
            return true;
        }

        String message = String.join(" ", args);
        String result = Messenger.createMessageForPlayer(new Random().nextBoolean() ? "try.goodResult" : "try.badResult", "", "");
        getServer().broadcastMessage(Messenger.createMessageForPlayer("try.prefix", sender.getName(), message + result));
        return true;
    }
}
