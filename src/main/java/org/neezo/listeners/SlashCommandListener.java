package org.neezo.listeners;

import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.neezo.commands.CommandRegistry;
import org.neezo.commands.SlashCommand;

import java.util.Map;
import java.util.Objects;

public class SlashCommandListener extends ListenerAdapter {
    private final Map<String, SlashCommand> commands;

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
