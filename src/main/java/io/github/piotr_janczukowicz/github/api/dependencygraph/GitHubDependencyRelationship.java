package io.github.piotr_janczukowicz.github.api.dependencygraph;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubDependencyRelationship {
    DIRECT("direct"),
    INDIRECT("indirect");

    private static final EnumUtils.ValueIndex<GitHubDependencyRelationship> VALUE_INDEX =
            EnumUtils.index(GitHubDependencyRelationship.class, GitHubDependencyRelationship::value);

    private final String value;

    GitHubDependencyRelationship(final String value) {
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
    public static GitHubDependencyRelationship of(final String value) {
        return VALUE_INDEX.require(value, "dependency relationship");
    }
}
