package org.neezo.services;

import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.entities.Role;
import org.neezo.models.UserInfo;

import java.util.Objects;

/**
 * Utility service responsible for extracting Discord user and guild membership
 * details from a JDA {@link Member} entity into a {@link UserInfo} record.
 */
public final class UserInfoService {

    private UserInfoService() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    /**
     * Builds an immutable {@link UserInfo} snapshot from the given guild member.
     *
     * @param user the guild {@link Member} whose profile information is extracted
     * @return a populated {@link UserInfo} record
     * @throws NullPointerException if {@code user} is {@code null}
     */
    public static UserInfo getUserInfo(Member user) {
        Objects.requireNonNull(user, "user must not be null");
        return new UserInfo(
                user.getEffectiveName(),
                user.getUser().getName(),
                user.getEffectiveAvatarUrl(),
                user.getTimeCreated(),
                user.getTimeJoined(),
                user.getRoles().stream()
                        .map(Role::getAsMention)
                        .toList()
        );
    }
}
