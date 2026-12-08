package org.neezo.config;

import io.github.cdimascio.dotenv.Dotenv;

/**
 * Loads and validates environment configuration properties required by the bot
 * from a {@code .env} file.
 */
public class BotConfig {
    private final String botToken;
    private final String guildId;

    /**
     * Loads the {@code BOT_TOKEN} and {@code TEST_GUILD_ID} variables from the
     * environment file and ensures both are present.
     *
     * @throws IllegalStateException if {@code BOT_TOKEN} or {@code TEST_GUILD_ID} is missing
     */
    public BotConfig() {
        Dotenv dotenv = Dotenv.load();
        this.botToken = dotenv.get("BOT_TOKEN");
        this.guildId = dotenv.get("TEST_GUILD_ID");
        if (botToken == null || guildId == null)
            throw new IllegalStateException("Bot token or guild id not set in .env file");
    }

    /**
     * Returns the Discord bot authentication token.
     *
     * @return the bot token
     */
    public String getBotToken() {
        return botToken;
    }

    /**
     * Returns the target Discord guild ID used for command registration.
     *
     * @return the guild ID
     */
    public String getGuildId() {
        return guildId;
    }
}
