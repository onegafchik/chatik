package io.github.onegafchik.chatik;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import java.util.HashSet;
import java.util.Set;

import static org.bukkit.Bukkit.getServer;

public class Listener implements org.bukkit.event.Listener {

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onChatEvent(AsyncPlayerChatEvent event) {
        event.setCancelled(true);

        Player sender = event.getPlayer();

        if (event.getMessage().charAt(0) == '!') {
            getServer().spigot().broadcast(Messenger.createClickableMessageForTell(sender.getName(),
                    Messenger.createMessageForPlayer("globalPrefix", sender.getName(), event.getMessage().substring(1))
            ));
            return;
        }

        Set<Player> playersSet = new HashSet<>();

        for (Player player : getServer().getOnlinePlayers()) {
            if (player.getUniqueId().equals(sender.getUniqueId()) || !player.getWorld().equals(sender.getWorld())) continue;
            if (player.getLocation().distanceSquared(sender.getLocation()) <= Math.pow(Chatik.getInstance().getConfig().getInt("radius"), 2) + 1)
                playersSet.add(player);
        }

        if (playersSet.isEmpty()) {
            sender.sendMessage(Messenger.createMessageForPlayer("noOneAroundMessage", "", ""));
            return;
        }

        String message = Messenger.createMessageForPlayer("localPrefix", sender.getName(), event.getMessage());

        playersSet.add(sender);
        playersSet.forEach(player -> player.sendMessage(message));
    }
}
