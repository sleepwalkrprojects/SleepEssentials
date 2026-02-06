package com.sleepessentials;

import com.sleepessentials.commands.*;
import com.sleepessentials.listeners.PlayerListener;
import org.bukkit.plugin.java.JavaPlugin;

public class SleepEssentials extends JavaPlugin {
    
    private static SleepEssentials instance;
    
    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();
        registerCommands();
        getServer().getPluginManager().registerEvents(new PlayerListener(this), this);
        getLogger().info("SleepEssentials has been enabled!");
    }
    
    @Override
    public void onDisable() {
        getLogger().info("SleepEssentials has been disabled!");
    }
    
    private void registerCommands() {
        getCommand("heal").setExecutor(new HealCommand());
        getCommand("feed").setExecutor(new FeedCommand());
        getCommand("fly").setExecutor(new FlyCommand());
        getCommand("speed").setExecutor(new SpeedCommand());
        getCommand("gm").setExecutor(new GamemodeCommand());
        getCommand("tpa").setExecutor(new TpaCommand());
        getCommand("tpaccept").setExecutor(new TpaCommand());
        getCommand("tpdeny").setExecutor(new TpaCommand());
        getCommand("home").setExecutor(new HomeCommand(this));
        getCommand("sethome").setExecutor(new HomeCommand(this));
        getCommand("delhome").setExecutor(new HomeCommand(this));
        getCommand("warp").setExecutor(new WarpCommand(this));
        getCommand("setwarp").setExecutor(new WarpCommand(this));
        getCommand("delwarp").setExecutor(new WarpCommand(this));
        getCommand("spawn").setExecutor(new SpawnCommand(this));
        getCommand("setspawn").setExecutor(new SpawnCommand(this));
    }
    
    public static SleepEssentials getInstance() {
        return instance;
    }
}
