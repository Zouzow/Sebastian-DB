package org.neezo.commands;

import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.utils.TimeFormat;
import org.neezo.models.ServerInfo;
import org.neezo.services.ServerInfoService;

import java.awt.*;

/**
 * Slash command that displays metadata, member counts, and boost statistics
 * for the current Discord server in an ephemeral rich embed.
 */
public class ServerInfoCommand extends AbstractSlashCommand {

    /**
     * Constructs the {@code /serverinfo} command with its name and description.
     */
    public ServerInfoCommand() {
        super(
                "serverinfo",
                "Gives a list of info about the server"
        );
    }

    @Override
    public void execute(SlashCommandInteractionEvent event) {
        Guild guild = event.getGuild();
        if (guild == null) {
            event.reply("This command can only be used inside a server.")
                    .setEphemeral(true)
                    .queue();
            return;
        }

        ServerInfo info = ServerInfoService.getServerInfo(guild);

        EmbedBuilder embed = new EmbedBuilder()
                .setTitle("Server Information — " + info.serverName())
                .setColor(new Color(0xD97706))
                .addField("Owner", "<@" + info.ownerId() + ">", true)
                .addField("Members", String.valueOf(info.memberCount()), true)
                .addField("Roles", String.valueOf(info.roleCount()), true)
                .addField("Boosts", "Level " + info.boostTier() + " (" + info.boostCount() + " boosts)", true)
                .addField("Created", TimeFormat.DATE_LONG.format(info.createdAt())
                        + "\n(" + TimeFormat.RELATIVE.format(info.createdAt()) + ")", false);

        if (info.description() != null && !info.description().isBlank()) {
            embed.setDescription(info.description());
        }
        if (info.iconUrl() != null) {
            embed.setThumbnail(info.iconUrl());
        }
        if (info.bannerUrl() != null) {
            embed.setImage(info.bannerUrl());
        }

        event.replyEmbeds(embed.build()).setEphemeral(true).queue();
    }
}
