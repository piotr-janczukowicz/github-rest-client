package io.github.piotr_janczukowicz.github.api.teams;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubTeamListType {
    ALL("all"),
    ENTERPRISE("enterprise"),
    ORGANIZATION("organization");

    private static final EnumUtils.ValueIndex<GitHubTeamListType> VALUE_INDEX =
            EnumUtils.index(GitHubTeamListType.class, GitHubTeamListType::value);

    private final String value;

    GitHubTeamListType(final String value) {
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
    public static GitHubTeamListType of(final String value) {
        return VALUE_INDEX.require(value, "team list type");
    }
}
