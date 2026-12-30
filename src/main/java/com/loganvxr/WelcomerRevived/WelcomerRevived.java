package com.loganvxr.WelcomerRevived;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;

import java.util.Map;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.java.JavaPlugin;

import com.loganvxr.WelcomerRevived.commands.Messages;
import com.loganvxr.WelcomerRevived.commands.TotalJoins;
import com.loganvxr.WelcomerRevived.utils.UpdatePlaceholders;

import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;

public final class WelcomerRevived extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        ConfigManager.init(this);

        // Register listeners
        getServer().getPluginManager().registerEvents(this, this);

        // Register commands
        this.getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, event -> {
            event.registrar().register(Messages.createCommand(), "View or update the current welcomer messages config");
        });

        this.getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, event -> {
            event.registrar().register(TotalJoins.createCommand(), "View or modify the amount of unique player joins");
        });
    }

    @Override
    public void onDisable() {
        ConfigManager.save();
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        MiniMessage mm = MiniMessage.miniMessage();
        
        Player player = event.getPlayer();

        if (!player.hasPlayedBefore()) {
            ConfigManager.totalJoins += 1;
            ConfigManager.save();
            String formattedMessage = UpdatePlaceholders.updatePlaceholders(event.getPlayer(), ConfigManager.firstJoinMessage, Map.of("%player%", player.getName()));
            
            Component message = mm.deserialize(formattedMessage);
            event.joinMessage(message);
            return;
        }

        String formattedMessage = UpdatePlaceholders.updatePlaceholders(event.getPlayer(), ConfigManager.joinMessage, Map.of("%player%", player.getName()));
        Component message = mm.deserialize(formattedMessage);
        event.joinMessage(message);

    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        MiniMessage mm = MiniMessage.miniMessage();
        
        Player player = event.getPlayer();
        String formattedMessage = UpdatePlaceholders.updatePlaceholders(event.getPlayer(), ConfigManager.leaveMessage, Map.of("%player%", player.getName()));
        Component message = mm.deserialize(formattedMessage);

        event.quitMessage(message);
    }
}
