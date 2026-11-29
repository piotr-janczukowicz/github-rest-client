package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubUserType {
    USER("User"),
    ORGANIZATION("Organization"),
    BOT("Bot"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubUserType> VALUE_INDEX =
            EnumUtils.index(GitHubUserType.class, GitHubUserType::value);

    private final String value;

    GitHubUserType(final String value) {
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
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    @JsonCreator
    public static GitHubUserType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
