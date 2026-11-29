package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRepositoryVisibility {
    PUBLIC("public"),
    PRIVATE("private"),
    INTERNAL("internal");

    private static final EnumUtils.ValueIndex<GitHubRepositoryVisibility> VALUE_INDEX =
            EnumUtils.index(GitHubRepositoryVisibility.class, GitHubRepositoryVisibility::value);

    private final String value;

    GitHubRepositoryVisibility(final String value) {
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
    public static GitHubRepositoryVisibility of(final String value) {
        return VALUE_INDEX.require(value, "repository visibility");
    }
}
