package com.loganvxr.WelcomerRevived.commands;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import com.loganvxr.WelcomerRevived.ConfigManager;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.tree.LiteralCommandNode;

import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;

public class TotalJoins {
    public static LiteralCommandNode<CommandSourceStack> createCommand() {
        return Commands.literal("totaljoins")
            .executes(ctx -> {
                CommandSender sender = ctx.getSource().getSender();

                if (!(sender instanceof Player player)) {
                    sender.sendRichMessage("<red>Only players can use this command.</red>");
                    return Command.SINGLE_SUCCESS;
                }

                String formattedMessage = String.format("%,d", ConfigManager.totalJoins);
                player.sendRichMessage("<green>" + formattedMessage + "</green> total unique player joins");

                return Command.SINGLE_SUCCESS;
            }).build();
    }
}