package io.github.piotr_janczukowicz.github.api.dependabot;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubDependabotAlertState {
    AUTO_DISMISSED("auto_dismissed"),
    DISMISSED("dismissed"),
    FIXED("fixed"),
    OPEN("open"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubDependabotAlertState> VALUE_INDEX =
            EnumUtils.index(GitHubDependabotAlertState.class, GitHubDependabotAlertState::value);

    private final String value;

    GitHubDependabotAlertState(final String value) {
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
    public static GitHubDependabotAlertState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
