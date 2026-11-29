package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubOrgVariableVisibility {
    ALL("all"),
    PRIVATE("private"),
    SELECTED("selected");

    private static final EnumUtils.ValueIndex<GitHubOrgVariableVisibility> VALUE_INDEX =
            EnumUtils.index(GitHubOrgVariableVisibility.class, GitHubOrgVariableVisibility::value);

    private final String value;

    GitHubOrgVariableVisibility(final String value) {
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
    public static GitHubOrgVariableVisibility of(final String value) {
        return VALUE_INDEX.require(value, "org variable visibility");
    }
}
