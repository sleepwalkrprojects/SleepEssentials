package com.sleepessentials.listeners;

import com.sleepessentials.SleepEssentials;
import org.bukkit.ChatColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerListener implements Listener {
    
    private final SleepEssentials plugin;
    
    public PlayerListener(SleepEssentials plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        if (plugin.getConfig().getBoolean("join-messages.enabled", true)) {
            String message = plugin.getConfig().getString("join-messages.format", "&e{player} joined the game");
            message = ChatColor.translateAlternateColorCodes('&', message);
            message = message.replace("{player}", event.getPlayer().getName());
            event.setJoinMessage(message);
        } else {
            event.setJoinMessage(null);
        }
    }
    
    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        if (plugin.getConfig().getBoolean("leave-messages.enabled", true)) {
            String message = plugin.getConfig().getString("leave-messages.format", "&e{player} left the game");
            message = ChatColor.translateAlternateColorCodes('&', message);
            message = message.replace("{player}", event.getPlayer().getName());
            event.setQuitMessage(message);
        } else {
            event.setQuitMessage(null);
        }
    }
}
