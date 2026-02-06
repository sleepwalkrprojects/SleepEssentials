package com.sleepessentials.commands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class HealCommand implements CommandExecutor {
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            if (!(sender instanceof Player)) {
                sender.sendMessage(ChatColor.RED + "Only players can heal themselves!");
                return true;
            }
            Player player = (Player) sender;
            healPlayer(player);
            player.sendMessage(ChatColor.GREEN + "You have been healed!");
            return true;
        }
        
        if (args.length == 1) {
            if (!sender.hasPermission("sleepessentials.heal.others")) {
                sender.sendMessage(ChatColor.RED + "You don't have permission to heal others!");
                return true;
            }
            
            Player target = Bukkit.getPlayer(args[0]);
            if (target == null) {
                sender.sendMessage(ChatColor.RED + "Player not found!");
                return true;
            }
            
            healPlayer(target);
            target.sendMessage(ChatColor.GREEN + "You have been healed by " + sender.getName() + "!");
            sender.sendMessage(ChatColor.GREEN + "You healed " + target.getName() + "!");
            return true;
        }
        
        return false;
    }
    
    private void healPlayer(Player player) {
        player.setHealth(player.getMaxHealth());
        player.setFoodLevel(20);
        player.setSaturation(20f);
        player.setFireTicks(0);
    }
}
