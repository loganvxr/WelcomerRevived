package com.loganvxr.WelcomerRevived.utils;

import java.util.Map;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import me.clip.placeholderapi.PlaceholderAPI;

public class UpdatePlaceholders {

    public static String updatePlaceholders(
            Player player,
            String original,
            Map<String, String> replacements
    ) {
        if (original == null) return null;

        String result = original;

        // Resolve native placeholders.
        if (replacements != null) {
            for (Map.Entry<String, String> entry : replacements.entrySet()) {
                result = result.replace(entry.getKey(), entry.getValue());
            }
        }

        // Resolve external placeholders.
        if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            result = PlaceholderAPI.setPlaceholders(player, result);
        }

        return result;
    }
}