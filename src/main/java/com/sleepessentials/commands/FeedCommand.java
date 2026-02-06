package com.sleepessentials.commands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class FeedCommand implements CommandExecutor {
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            if (!(sender instanceof Player)) {
                sender.sendMessage(ChatColor.RED + "Only players can feed themselves!");
                return true;
            }
            Player player = (Player) sender;
            feedPlayer(player);
            player.sendMessage(ChatColor.GREEN + "You have been fed!");
            return true;
        }
        
        if (args.length == 1) {
            if (!sender.hasPermission("sleepessentials.feed.others")) {
                sender.sendMessage(ChatColor.RED + "You don't have permission to feed others!");
                return true;
            }
            
            Player target = Bukkit.getPlayer(args[0]);
            if (target == null) {
                sender.sendMessage(ChatColor.RED + "Player not found!");
                return true;
            }
            
            feedPlayer(target);
            target.sendMessage(ChatColor.GREEN + "You have been fed by " + sender.getName() + "!");
            sender.sendMessage(ChatColor.GREEN + "You fed " + target.getName() + "!");
            return true;
        }
        
        return false;
    }
    
    private void feedPlayer(Player player) {
        player.setFoodLevel(20);
        player.setSaturation(20f);
    }
}
