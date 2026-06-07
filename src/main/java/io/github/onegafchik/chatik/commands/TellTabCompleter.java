package io.github.onegafchik.chatik.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

import java.util.List;

import static org.bukkit.Bukkit.getServer;

public class TellTabCompleter implements TabCompleter {

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 1) {
            return getServer().getOnlinePlayers().stream()
                    .filter(player -> !player.getName().equals(sender.getName()))
                    .map(player -> player.getName()).toList();
        }

        return List.of();
    }
}
