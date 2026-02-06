package com.sleepessentials.commands;

import com.sleepessentials.SleepEssentials;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

public class HomeCommand implements CommandExecutor {
    
    private final SleepEssentials plugin;
    
    public HomeCommand(SleepEssentials plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Only players can use home commands!");
            return true;
        }
        
        Player player = (Player) sender;
        
        if (label.equalsIgnoreCase("sethome")) {
            return handleSethome(player, args);
        } else if (label.equalsIgnoreCase("home")) {
            return handleHome(player, args);
        } else if (label.equalsIgnoreCase("delhome")) {
            return handleDelhome(player, args);
        }
        
        return false;
    }
    
    private boolean handleSethome(Player player, String[] args) {
        String homeName = args.length > 0 ? args[0] : "home";
        
        Location loc = player.getLocation();
        String path = "homes." + player.getUniqueId() + "." + homeName;
        
        plugin.getConfig().set(path + ".world", loc.getWorld().getName());
        plugin.getConfig().set(path + ".x", loc.getX());
        plugin.getConfig().set(path + ".y", loc.getY());
        plugin.getConfig().set(path + ".z", loc.getZ());
        plugin.getConfig().set(path + ".yaw", loc.getYaw());
        plugin.getConfig().set(path + ".pitch", loc.getPitch());
        plugin.saveConfig();
        
        player.sendMessage(ChatColor.GREEN + "Home '" + homeName + "' set!");
        return true;
    }
    
    private boolean handleHome(Player player, String[] args) {
        String homeName = args.length > 0 ? args[0] : "home";
        String path = "homes." + player.getUniqueId() + "." + homeName;
        
        if (!plugin.getConfig().contains(path)) {
            player.sendMessage(ChatColor.RED + "Home '" + homeName + "' not found!");
            return true;
        }
        
        ConfigurationSection homeSection = plugin.getConfig().getConfigurationSection(path);
        Location loc = new Location(
            plugin.getServer().getWorld(homeSection.getString("world")),
            homeSection.getDouble("x"),
            homeSection.getDouble("y"),
            homeSection.getDouble("z"),
            (float) homeSection.getDouble("yaw"),
            (float) homeSection.getDouble("pitch")
        );
        
        player.teleport(loc);
        player.sendMessage(ChatColor.GREEN + "Teleported to home '" + homeName + "'!");
        return true;
    }
    
    private boolean handleDelhome(Player player, String[] args) {
        if (args.length == 0) {
            player.sendMessage(ChatColor.RED + "Usage: /delhome <name>");
            return true;
        }
        
        String homeName = args[0];
        String path = "homes." + player.getUniqueId() + "." + homeName;
        
        if (!plugin.getConfig().contains(path)) {
            player.sendMessage(ChatColor.RED + "Home '" + homeName + "' not found!");
            return true;
        }
        
        plugin.getConfig().set(path, null);
        plugin.saveConfig();
        
        player.sendMessage(ChatColor.GREEN + "Home '" + homeName + "' deleted!");
        return true;
    }
}
