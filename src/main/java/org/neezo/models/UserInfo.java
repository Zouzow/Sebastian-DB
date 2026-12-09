package org.neezo.models;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Objects;

/**
 * Immutable data carrier holding Discord profile and guild membership details for a user.
 *
 * @param displayName the user's effective display name (guild nickname or global display name)
 * @param username    the user's unique Discord username
 * @param avatarUrl   the URL of the user's effective avatar image
 * @param createdAt   the timestamp when the Discord account was created
 * @param joinedAt    the timestamp when the user joined the guild, or {@code null} if unavailable
 * @param roles       an unmodifiable list of role mention strings assigned to the user in the guild
 */
public record UserInfo(
        String displayName,
        String username,
        String avatarUrl,
        OffsetDateTime createdAt,
        OffsetDateTime joinedAt,
        List<String> roles
) {
    /**
     * Validates non-null required fields and ensures defensive immutability for {@code roles}.
     */
    public UserInfo {
        Objects.requireNonNull(displayName, "displayName must not be null");
        Objects.requireNonNull(username, "username must not be null");
        Objects.requireNonNull(avatarUrl, "avatarUrl must not be null");
        Objects.requireNonNull(createdAt, "createdAt must not be null");
        roles = (roles != null) ? List.copyOf(roles) : List.of();
    }
}
