package io.github.piotr_janczukowicz.github.api.checks;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubUpdateCheckRunStatus {
    QUEUED("queued"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    WAITING("waiting"),
    REQUESTED("requested"),
    PENDING("pending");

    private static final EnumUtils.ValueIndex<GitHubUpdateCheckRunStatus> VALUE_INDEX =
            EnumUtils.index(GitHubUpdateCheckRunStatus.class, GitHubUpdateCheckRunStatus::value);

    private final String value;

    GitHubUpdateCheckRunStatus(final String value) {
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
    public static GitHubUpdateCheckRunStatus of(final String value) {
        return VALUE_INDEX.require(value, "update check run status");
    }
}
