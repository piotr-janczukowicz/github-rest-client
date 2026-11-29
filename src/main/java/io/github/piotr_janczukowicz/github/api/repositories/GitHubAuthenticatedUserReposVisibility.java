package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubAuthenticatedUserReposVisibility {
    ALL("all"),
    PUBLIC("public"),
    PRIVATE("private");

    private static final EnumUtils.ValueIndex<GitHubAuthenticatedUserReposVisibility> VALUE_INDEX = EnumUtils.index(
            GitHubAuthenticatedUserReposVisibility.class, GitHubAuthenticatedUserReposVisibility::value);

    private final String value;

    GitHubAuthenticatedUserReposVisibility(final String value) {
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
    public static GitHubAuthenticatedUserReposVisibility of(final String value) {
        return VALUE_INDEX.require(value, "authenticated user repos visibility");
    }
}
