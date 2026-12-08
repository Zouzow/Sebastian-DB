package org.neezo.config;

import io.github.cdimascio.dotenv.Dotenv;

public class BotConfig {
    private final String botToken;
    private final String guildId;

    public BotConfig() {
        Dotenv dotenv = Dotenv.load();
        this.botToken = dotenv.get("BOT_TOKEN");
        this.guildId = dotenv.get("TEST_GUILD_ID");
        if (botToken == null || guildId == null)
            throw new IllegalStateException("Bot token or guild id not set in .env file");
    }

    public String getBotToken() {
        return botToken;
    }

    public String getGuildId() {
        return guildId;
    }
}
