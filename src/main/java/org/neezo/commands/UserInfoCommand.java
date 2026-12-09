package org.neezo.commands;

import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.OptionMapping;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;
import net.dv8tion.jda.api.utils.TimeFormat;
import org.neezo.models.UserInfo;
import org.neezo.services.UserInfoService;

import java.awt.*;

/**
 * Slash command that displays profile and guild membership details
 * for a target server member in an ephemeral rich embed.
 */
public class UserInfoCommand extends AbstractSlashCommand {

    /**
     * Constructs the {@code /userinfo} command with an optional {@code user} parameter.
     */
    public UserInfoCommand() {
        super(
                "userinfo",
                "Gives a list of info about the user",
                new OptionData(
                        OptionType.USER,
                        "user",
                        "The user you want infos about",
                        false
                )
        );
    }

    @Override
    public void execute(SlashCommandInteractionEvent event) {
        OptionMapping userOption = event.getOption("user");
        Member member = (userOption != null) ? userOption.getAsMember() : event.getMember();

        if (member == null) {
            event.reply("This user is not a member of this server.")
                    .setEphemeral(true)
                    .queue();
            return;
        }
        UserInfo userInfo = UserInfoService.getUserInfo(member);
        String rolesText = userInfo.roles().isEmpty()
                ? "None"
                : String.join(", ", userInfo.roles());

        EmbedBuilder embed = new EmbedBuilder()
                .setTitle("User Information — " + userInfo.displayName())
                .setThumbnail(userInfo.avatarUrl())
                .setColor(member.getColor() != null ? member.getColor() : new Color(0xD97706))
                .addField("Username", "@" + userInfo.username(), true)
                .addField("Account Created", TimeFormat.DATE_LONG.format(userInfo.createdAt())
                        + "\n(" + TimeFormat.RELATIVE.format(userInfo.createdAt()) + ")", false)
                .addField("Joined Server", TimeFormat.DATE_LONG.format(userInfo.joinedAt())
                        + "\n(" + TimeFormat.RELATIVE.format(userInfo.joinedAt()) + ")", false)
                .addField("Roles (" + userInfo.roles().size() + ")", rolesText, false);

        event.replyEmbeds(embed.build()).setEphemeral(true).queue();
    }
}
