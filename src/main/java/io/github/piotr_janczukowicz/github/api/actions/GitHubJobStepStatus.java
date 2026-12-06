package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubJobStepStatus {
    QUEUED("queued"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    PENDING("pending"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubJobStepStatus> VALUE_INDEX =
            EnumUtils.index(GitHubJobStepStatus.class, GitHubJobStepStatus::value);

    private final String value;

    GitHubJobStepStatus(final String value) {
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
    public static GitHubJobStepStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
