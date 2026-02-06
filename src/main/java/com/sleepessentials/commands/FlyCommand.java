package com.sleepessentials.commands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class FlyCommand implements CommandExecutor {
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            if (!(sender instanceof Player)) {
                sender.sendMessage(ChatColor.RED + "Only players can toggle flight!");
                return true;
            }
            Player player = (Player) sender;
            toggleFlight(player);
            player.sendMessage(ChatColor.GREEN + "Flight " + (player.getAllowFlight() ? "enabled" : "disabled") + "!");
            return true;
        }
        
        if (args.length == 1) {
            if (!sender.hasPermission("sleepessentials.fly.others")) {
                sender.sendMessage(ChatColor.RED + "You don't have permission to toggle flight for others!");
                return true;
            }
            
            Player target = Bukkit.getPlayer(args[0]);
            if (target == null) {
                sender.sendMessage(ChatColor.RED + "Player not found!");
                return true;
            }
            
            toggleFlight(target);
            target.sendMessage(ChatColor.GREEN + "Flight " + (target.getAllowFlight() ? "enabled" : "disabled") + " by " + sender.getName() + "!");
            sender.sendMessage(ChatColor.GREEN + "Flight " + (target.getAllowFlight() ? "enabled" : "disabled") + " for " + target.getName() + "!");
            return true;
        }
        
        return false;
    }
    
    private void toggleFlight(Player player) {
        player.setAllowFlight(!player.getAllowFlight());
        if (!player.getAllowFlight()) {
            player.setFlying(false);
        }
    }
}
