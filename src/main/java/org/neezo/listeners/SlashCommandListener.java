package org.neezo.listeners;

import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.events.session.ReadyEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.interactions.commands.build.CommandData;
import net.dv8tion.jda.api.interactions.commands.build.Commands;
import org.neezo.commands.PingCommand;
import org.neezo.commands.SlashCommand;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SlashCommandListener extends ListenerAdapter {
    private final Map<String, SlashCommand> commands = new HashMap<>();
    private final String guildId;

    public SlashCommandListener(String guildId) { // temporary
        this.guildId = guildId;
        register(new PingCommand());
    }

    public void register(SlashCommand slashCommand) {
        commands.put(slashCommand.getName().toLowerCase(), slashCommand);
    }

    @Override
    public void onReady(ReadyEvent event) {
        List<CommandData> commandsList = new ArrayList<>();
        for (SlashCommand slashCommand : commands.values()) {
            commandsList.add(Commands.slash(slashCommand.getName(), slashCommand.getDescription())
                    .addOptions(slashCommand.getOptions())
            );
        }
        Guild guild = event.getJDA().getGuildById(guildId);
        if (guild != null) {
            guild.updateCommands().addCommands(commandsList).queue();
        }
    }

    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        SlashCommand command = commands.get(event.getName().toLowerCase());
        if (command != null) {
            command.execute(event);
        }
    }
}
