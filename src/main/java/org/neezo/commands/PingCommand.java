package org.neezo.commands;

import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;

public class PingCommand extends AbstractSlashCommand {

    public PingCommand() {
        super("ping", "Replies with `Pong!` to the user.");
    }

    @Override
    public void execute(SlashCommandInteractionEvent event) {
        event.reply("Pong!").queue();
    }
}
