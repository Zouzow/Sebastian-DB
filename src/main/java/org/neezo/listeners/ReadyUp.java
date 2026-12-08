package org.neezo.listeners;

import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.events.session.ReadyEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.interactions.commands.build.CommandData;
import net.dv8tion.jda.api.interactions.commands.build.Commands;
import org.neezo.commands.CommandRegistry;
import org.neezo.commands.SlashCommand;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Listens for the JDA {@link ReadyEvent} and synchronizes all registered
 * slash commands with the target Discord guild upon startup.
 */
public class ReadyUp extends ListenerAdapter {
    private final List<CommandData> commands = new ArrayList<>();
    private final String guildId;

    /**
     * Constructs a startup listener that prepares slash command definitions
     * from the given registry for a specific Discord guild.
     *
     * @param guildId  the ID of the Discord guild where commands will be registered
     * @param registry the central registry providing the bot's slash commands
     */
    public ReadyUp(String guildId, CommandRegistry registry) {
        this.guildId = guildId;
        addSlashCommands(registry.getCommands());
    }

    private void addSlashCommands(Map<String, SlashCommand> slashCommands) {
        for (SlashCommand command : slashCommands.values()) {
            commands.add(
                    Commands.slash(command.getName(), command.getDescription())
                            .addOptions(command.getOptions())
            );
        }
    }

    @Override
    public void onReady(ReadyEvent event) {
        Guild guild = event.getJDA().getGuildById(guildId);
        if (guild != null) {
            guild.updateCommands().addCommands(commands).queue();
        }
    }
}
