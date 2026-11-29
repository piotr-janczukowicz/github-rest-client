package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubPublicReposVisibility {
    ALL("all"),
    PUBLIC("public");

    private static final EnumUtils.ValueIndex<GitHubPublicReposVisibility> VALUE_INDEX =
            EnumUtils.index(GitHubPublicReposVisibility.class, GitHubPublicReposVisibility::value);

    private final String value;

    GitHubPublicReposVisibility(final String value) {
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
    public static GitHubPublicReposVisibility of(final String value) {
        return VALUE_INDEX.require(value, "public repos visibility");
    }
}
