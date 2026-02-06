package com.sleepessentials.commands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class GamemodeCommand implements CommandExecutor {
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            sender.sendMessage(ChatColor.RED + "Usage: /gm <mode> [player]");
            sender.sendMessage(ChatColor.YELLOW + "Modes: survival/s/0, creative/c/1, adventure/a/2, spectator/sp/3");
            return true;
        }
        
        GameMode mode = parseGameMode(args[0]);
        if (mode == null) {
            sender.sendMessage(ChatColor.RED + "Invalid gamemode!");
            sender.sendMessage(ChatColor.YELLOW + "Valid modes: survival/s/0, creative/c/1, adventure/a/2, spectator/sp/3");
            return true;
        }
        
        if (args.length == 1) {
            if (!(sender instanceof Player)) {
                sender.sendMessage(ChatColor.RED + "Only players can set their own gamemode!");
                return true;
            }
            Player player = (Player) sender;
            player.setGameMode(mode);
            player.sendMessage(ChatColor.GREEN + "Gamemode set to " + mode.name().toLowerCase() + "!");
            return true;
        }
        
        if (args.length == 2) {
            if (!sender.hasPermission("sleepessentials.gamemode.others")) {
                sender.sendMessage(ChatColor.RED + "You don't have permission to set gamemode for others!");
                return true;
            }
            
            Player target = Bukkit.getPlayer(args[1]);
            if (target == null) {
                sender.sendMessage(ChatColor.RED + "Player not found!");
                return true;
            }
            
            target.setGameMode(mode);
            target.sendMessage(ChatColor.GREEN + "Gamemode set to " + mode.name().toLowerCase() + " by " + sender.getName() + "!");
            sender.sendMessage(ChatColor.GREEN + "Set " + target.getName() + "'s gamemode to " + mode.name().toLowerCase() + "!");
            return true;
        }
        
        return false;
    }
    
    private GameMode parseGameMode(String input) {
        switch (input.toLowerCase()) {
            case "survival":
            case "s":
            case "0":
                return GameMode.SURVIVAL;
            case "creative":
            case "c":
            case "1":
                return GameMode.CREATIVE;
            case "adventure":
            case "a":
            case "2":
                return GameMode.ADVENTURE;
            case "spectator":
            case "sp":
            case "3":
                return GameMode.SPECTATOR;
            default:
                return null;
        }
    }
}
