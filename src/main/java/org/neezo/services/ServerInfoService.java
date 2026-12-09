package org.neezo.services;

import net.dv8tion.jda.api.entities.Guild;
import org.neezo.models.ServerInfo;

import java.util.Objects;

/**
 * Utility service responsible for extracting Discord guild metadata and statistics
 * from a JDA {@link Guild} entity into a {@link ServerInfo} record.
 */
public final class ServerInfoService {

    private ServerInfoService() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    /**
     * Builds an immutable {@link ServerInfo} snapshot from the given Discord guild.
     *
     * @param guild the Discord {@link Guild} whose information is extracted
     * @return a populated {@link ServerInfo} record
     * @throws NullPointerException if {@code guild} is {@code null}
     */
    public static ServerInfo getServerInfo(Guild guild) {
        Objects.requireNonNull(guild, "guild must not be null");
        return new ServerInfo(
                guild.getName(),
                guild.getDescription(),
                guild.getIconUrl(),
                guild.getBannerUrl(),
                guild.getTimeCreated(),
                guild.getOwnerId(),
                guild.getMemberCount(),
                Math.max(0, guild.getRoles().size() - 1),
                guild.getBoostCount(),
                guild.getBoostTier().getKey()
        );
    }
}
