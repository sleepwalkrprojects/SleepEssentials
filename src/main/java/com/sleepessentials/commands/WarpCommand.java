package com.sleepessentials.commands;

import com.sleepessentials.SleepEssentials;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

public class WarpCommand implements CommandExecutor {
    
    private final SleepEssentials plugin;
    
    public WarpCommand(SleepEssentials plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (label.equalsIgnoreCase("setwarp")) {
            return handleSetwarp(sender, args);
        } else if (label.equalsIgnoreCase("warp")) {
            return handleWarp(sender, args);
        } else if (label.equalsIgnoreCase("delwarp")) {
            return handleDelwarp(sender, args);
        }
        
        return false;
    }
    
    private boolean handleSetwarp(CommandSender sender, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Only players can set warps!");
            return true;
        }
        
        if (args.length == 0) {
            sender.sendMessage(ChatColor.RED + "Usage: /setwarp <name>");
            return true;
        }
        
        Player player = (Player) sender;
        String warpName = args[0];
        Location loc = player.getLocation();
        String path = "warps." + warpName;
        
        plugin.getConfig().set(path + ".world", loc.getWorld().getName());
        plugin.getConfig().set(path + ".x", loc.getX());
        plugin.getConfig().set(path + ".y", loc.getY());
        plugin.getConfig().set(path + ".z", loc.getZ());
        plugin.getConfig().set(path + ".yaw", loc.getYaw());
        plugin.getConfig().set(path + ".pitch", loc.getPitch());
        plugin.saveConfig();
        
        sender.sendMessage(ChatColor.GREEN + "Warp '" + warpName + "' created!");
        return true;
    }
    
    private boolean handleWarp(CommandSender sender, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Only players can use warps!");
            return true;
        }
        
        if (args.length == 0) {
            sender.sendMessage(ChatColor.RED + "Usage: /warp <name>");
            return true;
        }
        
        Player player = (Player) sender;
        String warpName = args[0];
        String path = "warps." + warpName;
        
        if (!plugin.getConfig().contains(path)) {
            sender.sendMessage(ChatColor.RED + "Warp '" + warpName + "' not found!");
            return true;
        }
        
        ConfigurationSection warpSection = plugin.getConfig().getConfigurationSection(path);
        Location loc = new Location(
            plugin.getServer().getWorld(warpSection.getString("world")),
            warpSection.getDouble("x"),
            warpSection.getDouble("y"),
            warpSection.getDouble("z"),
            (float) warpSection.getDouble("yaw"),
            (float) warpSection.getDouble("pitch")
        );
        
        player.teleport(loc);
        player.sendMessage(ChatColor.GREEN + "Teleported to warp '" + warpName + "'!");
        return true;
    }
    
    private boolean handleDelwarp(CommandSender sender, String[] args) {
        if (args.length == 0) {
            sender.sendMessage(ChatColor.RED + "Usage: /delwarp <name>");
            return true;
        }
        
        String warpName = args[0];
        String path = "warps." + warpName;
        
        if (!plugin.getConfig().contains(path)) {
            sender.sendMessage(ChatColor.RED + "Warp '" + warpName + "' not found!");
            return true;
        }
        
        plugin.getConfig().set(path, null);
        plugin.saveConfig();
        
        sender.sendMessage(ChatColor.GREEN + "Warp '" + warpName + "' deleted!");
        return true;
    }
}
