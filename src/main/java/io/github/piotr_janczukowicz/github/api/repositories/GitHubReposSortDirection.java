package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubReposSortDirection {
    ASC("asc"),
    DESC("desc");

    private static final EnumUtils.ValueIndex<GitHubReposSortDirection> VALUE_INDEX =
            EnumUtils.index(GitHubReposSortDirection.class, GitHubReposSortDirection::value);

    private final String value;

    GitHubReposSortDirection(final String value) {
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
    public static GitHubReposSortDirection of(final String value) {
        return VALUE_INDEX.require(value, "repos sort direction");
    }
}
