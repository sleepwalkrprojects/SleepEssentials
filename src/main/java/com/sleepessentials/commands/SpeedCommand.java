package com.sleepessentials.commands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class SpeedCommand implements CommandExecutor {
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            sender.sendMessage(ChatColor.RED + "Usage: /speed <1-10> [player]");
            return true;
        }
        
        int speed;
        try {
            speed = Integer.parseInt(args[0]);
            if (speed < 1 || speed > 10) {
                sender.sendMessage(ChatColor.RED + "Speed must be between 1 and 10!");
                return true;
            }
        } catch (NumberFormatException e) {
            sender.sendMessage(ChatColor.RED + "Invalid speed value!");
            return true;
        }
        
        if (args.length == 1) {
            if (!(sender instanceof Player)) {
                sender.sendMessage(ChatColor.RED + "Only players can set their own speed!");
                return true;
            }
            Player player = (Player) sender;
            setSpeed(player, speed);
            player.sendMessage(ChatColor.GREEN + "Speed set to " + speed + "!");
            return true;
        }
        
        if (args.length == 2) {
            if (!sender.hasPermission("sleepessentials.speed.others")) {
                sender.sendMessage(ChatColor.RED + "You don't have permission to set speed for others!");
                return true;
            }
            
            Player target = Bukkit.getPlayer(args[1]);
            if (target == null) {
                sender.sendMessage(ChatColor.RED + "Player not found!");
                return true;
            }
            
            setSpeed(target, speed);
            target.sendMessage(ChatColor.GREEN + "Speed set to " + speed + " by " + sender.getName() + "!");
            sender.sendMessage(ChatColor.GREEN + "Set " + target.getName() + "'s speed to " + speed + "!");
            return true;
        }
        
        return false;
    }
    
    private void setSpeed(Player player, int speed) {
        float value = speed / 10f;
        if (player.isFlying()) {
            player.setFlySpeed(value);
        } else {
            player.setWalkSpeed(value);
        }
    }
}
