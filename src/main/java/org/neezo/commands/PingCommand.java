package org.neezo.commands;

import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;

/**
 * Slash command that checks bot responsiveness by replying with {@code Pong!}.
 */
public class PingCommand extends AbstractSlashCommand {

    /**
     * Constructs the {@code /ping} command with its name and description.
     */
    public PingCommand() {
        super("ping", "Replies with `Pong!` to the user.");
    }

    @Override
    public void execute(SlashCommandInteractionEvent event) {
        event.reply("Pong!").queue();
    }
}
