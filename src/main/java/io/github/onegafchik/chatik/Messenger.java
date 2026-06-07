package io.github.onegafchik.chatik;

import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.hover.content.Text;
import org.bukkit.ChatColor;

public class Messenger {

    public static String getColoredMessage(String message) {
        return ChatColor.translateAlternateColorCodes('&', message);
    }

    public static String getErrorMessage(String configString) {
        return  ChatColor.RED + Chatik.getInstance().getConfig().getString(configString, "");
    }

    public static String createMessageForPlayer(String configString, String senderName, String message) {
        return Messenger.getColoredMessage(Chatik.getInstance().getConfig().getString(configString, "").replace("{player}", senderName) + message);
    }

    public static TextComponent createClickableMessageForTell(String name, String message) {
        TextComponent messageComponent = new TextComponent(message);
        messageComponent.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new Text(Chatik.getInstance().getConfig().getString("hoverMessage", ""))));
        messageComponent.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/tell " + name + " "));

        return messageComponent;
    }
}
