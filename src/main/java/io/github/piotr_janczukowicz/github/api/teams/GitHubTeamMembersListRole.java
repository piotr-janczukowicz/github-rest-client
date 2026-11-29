package io.github.piotr_janczukowicz.github.api.teams;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubTeamMembersListRole {
    MEMBER("member"),
    MAINTAINER("maintainer"),
    ALL("all");

    private static final EnumUtils.ValueIndex<GitHubTeamMembersListRole> VALUE_INDEX =
            EnumUtils.index(GitHubTeamMembersListRole.class, GitHubTeamMembersListRole::value);

    private final String value;

    GitHubTeamMembersListRole(final String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    @JsonCreator
    public static GitHubTeamMembersListRole of(final String value) {
        return VALUE_INDEX.require(value, "team members list role");
    }
}
