package io.github.piotr_janczukowicz.github.api.commits;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubCommitStatusState {
    ERROR("error"),
    FAILURE("failure"),
    PENDING("pending"),
    SUCCESS("success"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubCommitStatusState> VALUE_INDEX =
            EnumUtils.index(GitHubCommitStatusState.class, GitHubCommitStatusState::value);

    private final String value;

    GitHubCommitStatusState(final String value) {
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
    public static GitHubCommitStatusState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
