package org.neezo.listeners;

import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.neezo.commands.CommandRegistry;
import org.neezo.commands.SlashCommand;

import java.util.Map;
import java.util.Objects;

/**
 * Listens for incoming Discord slash command interactions and dispatches
 * them to their corresponding {@link SlashCommand} implementation.
 */
public class SlashCommandListener extends ListenerAdapter {
    private final Map<String, SlashCommand> commands;

    /**
     * Constructs a listener backed by the commands registered in the given registry.
     *
     * @param registry the central registry containing available slash commands
     * @throws NullPointerException if {@code registry} or its command map is {@code null}
     */
    public SlashCommandListener(CommandRegistry registry) {
        this.commands = Objects.requireNonNull(registry.getCommands());
    }

    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        SlashCommand command = commands.get(event.getName().toLowerCase());
        if (command != null) {
            command.execute(event);
        }
    }
}
