package io.github.piotr_janczukowicz.github.api.dependabot;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubDependabotAlertUpdateState {
    DISMISSED("dismissed"),
    OPEN("open");

    private static final EnumUtils.ValueIndex<GitHubDependabotAlertUpdateState> VALUE_INDEX =
            EnumUtils.index(GitHubDependabotAlertUpdateState.class, GitHubDependabotAlertUpdateState::value);

    private final String value;

    GitHubDependabotAlertUpdateState(final String value) {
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
    public static GitHubDependabotAlertUpdateState of(final String value) {
        return VALUE_INDEX.require(value, "dependabot alert update state");
    }
}
