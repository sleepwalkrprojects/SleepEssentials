package com.sleepessentials.commands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class TpaCommand implements CommandExecutor {
    
    private static final Map<UUID, UUID> teleportRequests = new HashMap<>();
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Only players can use teleport commands!");
            return true;
        }
        
        Player player = (Player) sender;
        
        if (label.equalsIgnoreCase("tpa")) {
            return handleTpa(player, args);
        } else if (label.equalsIgnoreCase("tpaccept")) {
            return handleTpaccept(player);
        } else if (label.equalsIgnoreCase("tpdeny")) {
            return handleTpdeny(player);
        }
        
        return false;
    }
    
    private boolean handleTpa(Player player, String[] args) {
        if (args.length != 1) {
            player.sendMessage(ChatColor.RED + "Usage: /tpa <player>");
            return true;
        }
        
        Player target = Bukkit.getPlayer(args[0]);
        if (target == null) {
            player.sendMessage(ChatColor.RED + "Player not found!");
            return true;
        }
        
        if (target.equals(player)) {
            player.sendMessage(ChatColor.RED + "You can't teleport to yourself!");
            return true;
        }
        
        teleportRequests.put(target.getUniqueId(), player.getUniqueId());
        player.sendMessage(ChatColor.GREEN + "Teleport request sent to " + target.getName() + "!");
        target.sendMessage(ChatColor.YELLOW + player.getName() + " has requested to teleport to you.");
        target.sendMessage(ChatColor.YELLOW + "Use /tpaccept to accept or /tpdeny to deny.");
        
        return true;
    }
    
    private boolean handleTpaccept(Player player) {
        if (!teleportRequests.containsKey(player.getUniqueId())) {
            player.sendMessage(ChatColor.RED + "You have no pending teleport requests!");
            return true;
        }
        
        UUID requesterUUID = teleportRequests.remove(player.getUniqueId());
        Player requester = Bukkit.getPlayer(requesterUUID);
        
        if (requester == null) {
            player.sendMessage(ChatColor.RED + "The player who requested to teleport is no longer online!");
            return true;
        }
        
        requester.teleport(player.getLocation());
        player.sendMessage(ChatColor.GREEN + "Teleport request accepted!");
        requester.sendMessage(ChatColor.GREEN + "Teleporting to " + player.getName() + "...");
        
        return true;
    }
    
    private boolean handleTpdeny(Player player) {
        if (!teleportRequests.containsKey(player.getUniqueId())) {
            player.sendMessage(ChatColor.RED + "You have no pending teleport requests!");
            return true;
        }
        
        UUID requesterUUID = teleportRequests.remove(player.getUniqueId());
        Player requester = Bukkit.getPlayer(requesterUUID);
        
        player.sendMessage(ChatColor.GREEN + "Teleport request denied!");
        if (requester != null) {
            requester.sendMessage(ChatColor.RED + player.getName() + " denied your teleport request.");
        }
        
        return true;
    }
}
