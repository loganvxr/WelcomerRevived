package com.loganvxr.WelcomerRevived.commands;

import com.loganvxr.WelcomerRevived.ConfigManager;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.tree.LiteralCommandNode;

import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;

import org.bukkit.entity.Player;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class Messages {
    public static LiteralCommandNode<CommandSourceStack> createCommand() {
        return Commands.literal("messages")
            .requires(Commands.hasPermission("welcomerrevived.messages"))

            .then(Commands.literal("update")
                .then(buildUpdateBranch("leave", "leave", msg -> ConfigManager.leaveMessage = msg))
                .then(buildUpdateBranch("firstJoin", "first join", msg -> ConfigManager.firstJoinMessage = msg))
                .then(buildUpdateBranch("join", "join", msg -> ConfigManager.joinMessage = msg))            
            )

            .then(Commands.literal("view")
                .then(buildViewBranch("leave", "leave", () -> ConfigManager.leaveMessage))
                .then(buildViewBranch("firstJoin", "first join", () -> ConfigManager.firstJoinMessage))
                .then(buildViewBranch("join", "join", () -> ConfigManager.joinMessage))
        
            ).build();
    }

    private static LiteralArgumentBuilder<CommandSourceStack> buildUpdateBranch(String literalName, String displayName, Consumer<String> configSetter) {
        return Commands.literal(literalName)
            .then(Commands.argument("newMessage", StringArgumentType.greedyString())
                .executes(ctx -> {
                    if (!(ctx.getSource().getSender() instanceof Player player)) {
                        ctx.getSource().getSender().sendRichMessage("<red>Only players can use this command</red>");
                        return Command.SINGLE_SUCCESS;
                    }

                    String newMessage = StringArgumentType.getString(ctx, "newMessage").replace("'", "");
                    configSetter.accept(newMessage);
                    ConfigManager.save();

                    player.sendRichMessage("<green>Successfully updated the <gold>" + displayName + "</gold> message setting.</green>");
                    return Command.SINGLE_SUCCESS;
                })
            );
    }

    private static LiteralArgumentBuilder<CommandSourceStack> buildViewBranch(String literalName, String displayName, Supplier<String> configGetter) {
        return Commands.literal(literalName)
            .executes(ctx -> {
                if (!(ctx.getSource().getSender() instanceof Player player)) {
                    ctx.getSource().getSender().sendRichMessage("<red>Only players can use this command</red>");
                    return Command.SINGLE_SUCCESS;
                }

                player.sendRichMessage("The <gold>" + displayName + "</gold> message is currently set to <italic>'" + configGetter.get() + "'</italic>");
                return Command.SINGLE_SUCCESS;
            });
    }
}