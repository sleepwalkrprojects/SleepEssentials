package com.sleepessentials.commands;

import com.sleepessentials.SleepEssentials;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

public class SpawnCommand implements CommandExecutor {
    
    private final SleepEssentials plugin;
    
    public SpawnCommand(SleepEssentials plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (label.equalsIgnoreCase("setspawn")) {
            return handleSetspawn(sender);
        } else if (label.equalsIgnoreCase("spawn")) {
            return handleSpawn(sender);
        }
        
        return false;
    }
    
    private boolean handleSetspawn(CommandSender sender) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Only players can set spawn!");
            return true;
        }
        
        Player player = (Player) sender;
        Location loc = player.getLocation();
        
        plugin.getConfig().set("spawn.world", loc.getWorld().getName());
        plugin.getConfig().set("spawn.x", loc.getX());
        plugin.getConfig().set("spawn.y", loc.getY());
        plugin.getConfig().set("spawn.z", loc.getZ());
        plugin.getConfig().set("spawn.yaw", loc.getYaw());
        plugin.getConfig().set("spawn.pitch", loc.getPitch());
        plugin.saveConfig();
        
        sender.sendMessage(ChatColor.GREEN + "Spawn location set!");
        return true;
    }
    
    private boolean handleSpawn(CommandSender sender) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Only players can teleport to spawn!");
            return true;
        }
        
        Player player = (Player) sender;
        
        if (!plugin.getConfig().contains("spawn")) {
            player.sendMessage(ChatColor.RED + "Spawn has not been set yet!");
            return true;
        }
        
        ConfigurationSection spawnSection = plugin.getConfig().getConfigurationSection("spawn");
        Location loc = new Location(
            plugin.getServer().getWorld(spawnSection.getString("world")),
            spawnSection.getDouble("x"),
            spawnSection.getDouble("y"),
            spawnSection.getDouble("z"),
            (float) spawnSection.getDouble("yaw"),
            (float) spawnSection.getDouble("pitch")
        );
        
        player.teleport(loc);
        player.sendMessage(ChatColor.GREEN + "Teleported to spawn!");
        return true;
    }
}
