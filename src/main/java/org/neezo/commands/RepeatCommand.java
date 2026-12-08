package org.neezo.commands;

import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.OptionMapping;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;

/**
 * Slash command that echoes back a user-provided text message.
 */
public class RepeatCommand extends AbstractSlashCommand {

    /**
     * Constructs the {@code /repeat} command with a required {@code message} string option.
     */
    public RepeatCommand() {
        super(
                "repeat",
                "Repeat what the user says in option.",
                new OptionData(
                        OptionType.STRING,
                        "message",
                        "The message to repeat.",
                        true
                )
        );
    }


    @Override
    public void execute(SlashCommandInteractionEvent event) {
        OptionMapping messageOption = event.getOption("message");
        String message = messageOption.getAsString();
        event.reply(message).queue();
    }
}
