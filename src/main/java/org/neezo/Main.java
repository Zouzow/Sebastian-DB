package org.neezo;

import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.requests.GatewayIntent;
import org.neezo.commands.CommandRegistry;
import org.neezo.commands.PingCommand;
import org.neezo.commands.RepeatCommand;
import org.neezo.commands.UserInfoCommand;
import org.neezo.config.BotConfig;
import org.neezo.listeners.ReadyUp;
import org.neezo.listeners.SlashCommandListener;

/**
 * Entry point and composition root of the Sebastian Discord bot.
 * <p>
 * Initializes configuration, populates the command registry, wires event
 * listeners, and starts the JDA instance.
 */
public class Main {

    /**
     * Boots the Discord bot application.
     *
     * @param args command-line arguments (not used)
     * @throws IllegalStateException if required environment variables are missing
     */
    public static void main(String[] args) {
        BotConfig config = new BotConfig();
        CommandRegistry registry = new CommandRegistry();
        registry.registerAll(
                new PingCommand(),
                new RepeatCommand(),
                new UserInfoCommand()
        );
        ReadyUp ready = new ReadyUp(config.getGuildId(), registry);
        SlashCommandListener slashCommandListener = new SlashCommandListener(registry);

        JDABuilder.createDefault(config.getBotToken())
                .enableIntents(GatewayIntent.MESSAGE_CONTENT)
                .addEventListeners(ready, slashCommandListener)
                .build();

    }
}