package org.neezo.commands;

import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;

import java.util.List;

/**
 * Contract representing a Discord slash command with its metadata,
 * optional parameters, and execution behavior.
 */
public interface SlashCommand {

    /**
     * Returns the unique lowercase name of the slash command as invoked on Discord.
     *
     * @return the command name
     */
    String getName();

    /**
     * Returns the short description displayed to users in Discord's command picker.
     *
     * @return the command description
     */
    String getDescription();

    /**
     * Returns the list of options (arguments) accepted by this slash command.
     * Defaults to an empty list when the command takes no parameters.
     *
     * @return an unmodifiable list of {@link OptionData} definitions
     */
    default List<OptionData> getOptions() {
        return List.of();
    }

    /**
     * Executes the command logic when a user invokes it on Discord.
     *
     * @param event the interaction event containing context, user, and option mappings
     */
    void execute(SlashCommandInteractionEvent event);
}
