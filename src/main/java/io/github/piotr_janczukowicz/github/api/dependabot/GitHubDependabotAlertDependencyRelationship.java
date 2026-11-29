package io.github.piotr_janczukowicz.github.api.dependabot;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubDependabotAlertDependencyRelationship {
    UNKNOWN("unknown"),
    DIRECT("direct"),
    TRANSITIVE("transitive"),
    INCONCLUSIVE("inconclusive"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubDependabotAlertDependencyRelationship> VALUE_INDEX =
            EnumUtils.index(
                    GitHubDependabotAlertDependencyRelationship.class,
                    GitHubDependabotAlertDependencyRelationship::value);

    private final String value;

    GitHubDependabotAlertDependencyRelationship(final String value) {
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
    public static GitHubDependabotAlertDependencyRelationship of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
