package com.loganvxr.WelcomerRevived.commands;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import com.loganvxr.WelcomerRevived.ConfigManager;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.IntegerArgumentType;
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
            })

            .then(Commands.literal("add")
                .requires(Commands.hasPermission("welcomerrevived.totaljoins.modify"))
                .then(Commands.argument("amount", IntegerArgumentType.integer(1))
                    .executes(ctx -> {
                        CommandSender sender = ctx.getSource().getSender();
                        if (!(sender instanceof Player player)) {
                            sender.sendRichMessage("<red>Only players can use this command.</red>");
                            return Command.SINGLE_SUCCESS;
                        }

                        int amount = IntegerArgumentType.getInteger(ctx, "amount");
                        ConfigManager.totalJoins += amount;
                        ConfigManager.save();

                        String formattedJoins = String.format("%,d", ConfigManager.totalJoins);
                        player.sendRichMessage("<green>Successfully updated the <gold>total-joins</gold> amount to <gold>" + formattedJoins);

                        return Command.SINGLE_SUCCESS;
                    })
                )
            )

            .then(Commands.literal("subtract")
                .requires(Commands.hasPermission("welcomerrevived.totaljoins.modify"))
                .then(Commands.argument("amount", IntegerArgumentType.integer(1))
                    .executes(ctx -> {
                        CommandSender sender = ctx.getSource().getSender();
                        if (!(sender instanceof Player player)) {
                            sender.sendRichMessage("<red>Only players can use this command.</red>");
                            return Command.SINGLE_SUCCESS;
                        }

                        int amount = IntegerArgumentType.getInteger(ctx, "amount");
                        ConfigManager.totalJoins -= amount;
                        ConfigManager.save();
String formattedJoins = String.format("%,d", ConfigManager.totalJoins);
                        player.sendRichMessage("<green>Successfully updated the <gold>total-joins</gold> amount to <gold>" + formattedJoins);

                        return Command.SINGLE_SUCCESS;
                    })
                )
            )

            .then(Commands.literal("set")
                .requires(Commands.hasPermission("welcomerrevived.totaljoins.modify"))
                .then(Commands.argument("amount", IntegerArgumentType.integer(1))
                    .executes(ctx -> {
                        CommandSender sender = ctx.getSource().getSender();
                        if (!(sender instanceof Player player)) {
                            sender.sendRichMessage("<red>Only players can use this command.</red>");
                            return Command.SINGLE_SUCCESS;
                        }

                        int amount = IntegerArgumentType.getInteger(ctx, "amount");
                        ConfigManager.totalJoins = amount;
                        ConfigManager.save();

                        String formattedJoins = String.format("%,d", ConfigManager.totalJoins);
                        player.sendRichMessage("<green>Successfully updated the <gold>total-joins</gold> amount to <gold>" + formattedJoins);

                        return Command.SINGLE_SUCCESS;
                    })
                )
            )
            
            .build();
    }
}