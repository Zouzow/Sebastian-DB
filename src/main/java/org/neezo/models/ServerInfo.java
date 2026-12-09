package org.neezo.models;

import java.time.OffsetDateTime;
import java.util.Objects;

/**
 * Immutable data carrier holding Discord guild metadata, structure counts, and boost statistics.
 *
 * @param serverName  the name of the Discord guild
 * @param description the guild's description, or {@code null} if none is set
 * @param iconUrl     the URL of the guild's icon image, or {@code null} if none is set
 * @param bannerUrl   the URL of the guild's banner image, or {@code null} if unavailable
 * @param createdAt   the timestamp when the guild was created
 * @param ownerId     the Discord user ID of the guild owner
 * @param memberCount the total number of members in the guild
 * @param roleCount   the number of custom roles in the guild (excluding {@code @everyone})
 * @param boostCount  the total number of active server boosts
 * @param boostTier   the current server boost level ({@code 0} to {@code 3})
 */
public record ServerInfo(
        String serverName,
        String description,
        String iconUrl,
        String bannerUrl,
        OffsetDateTime createdAt,
        String ownerId,
        int memberCount,
        int roleCount,
        int boostCount,
        int boostTier
) {
    /**
     * Validates non-null required fields and ensures non-negative counts.
     */
    public ServerInfo {
        Objects.requireNonNull(serverName, "serverName must not be null");
        Objects.requireNonNull(createdAt, "createdAt must not be null");
        Objects.requireNonNull(ownerId, "ownerId must not be null");
        if (memberCount < 0 || roleCount < 0 || boostCount < 0 || boostTier < 0) {
            throw new IllegalArgumentException("Numeric counts must not be negative");
        }
    }
}
