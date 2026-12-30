package com.loganvxr.WelcomerRevived;

public class ConfigManager {
    private static WelcomerRevived plugin;

    public static int totalJoins;
    public static String leaveMessage;
    public static String firstJoinMessage;
    public static String joinMessage;

    public static void init(WelcomerRevived mainPlugin) {
        plugin = mainPlugin;
        load();
    }

    public static void load() {
        plugin.saveDefaultConfig();
        plugin.reloadConfig();

        totalJoins = plugin.getConfig().getInt("total-joins", 0);
        leaveMessage = plugin.getConfig().getString("goodbye-message", "Goodbye, %player%.");
        firstJoinMessage = plugin.getConfig().getString("first-welcome-message", "Welcome, %player%.");
        joinMessage = plugin.getConfig().getString("welcome-back-message", "Welcome back, %player%.");
    }

    public static void save() {
        plugin.getConfig().set("total-joins", totalJoins);
        plugin.getConfig().set("goodbye-message", leaveMessage);
        plugin.getConfig().set("first-welcome-message", firstJoinMessage);
        plugin.getConfig().set("welcome-back-message", joinMessage);
        
        plugin.saveConfig();
    }
}
