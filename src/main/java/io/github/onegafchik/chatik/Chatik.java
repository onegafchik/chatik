package io.github.onegafchik.chatik;

import io.github.onegafchik.chatik.commands.MeCommand;
import io.github.onegafchik.chatik.commands.TellCommand;
import io.github.onegafchik.chatik.commands.TellTabCompleter;
import io.github.onegafchik.chatik.commands.TryCommand;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

public final class Chatik extends JavaPlugin {

    private static Plugin instance;

    public static Plugin getInstance() { return instance; }

    @Override
    public void onEnable() {
        instance = this;

        this.saveDefaultConfig();

        getServer().getPluginCommand("me").setExecutor(new MeCommand());
        getServer().getPluginCommand("try").setExecutor(new TryCommand());

        getServer().getPluginCommand("tell").setExecutor(new TellCommand());
        getServer().getPluginCommand("tell").setTabCompleter(new TellTabCompleter());

        getServer().getPluginManager().registerEvents(new Listener(), this);
    }
}
