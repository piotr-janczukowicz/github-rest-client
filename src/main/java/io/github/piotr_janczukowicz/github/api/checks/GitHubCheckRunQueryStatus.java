package io.github.piotr_janczukowicz.github.api.checks;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubCheckRunQueryStatus {
    QUEUED("queued"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed");

    private static final EnumUtils.ValueIndex<GitHubCheckRunQueryStatus> VALUE_INDEX =
            EnumUtils.index(GitHubCheckRunQueryStatus.class, GitHubCheckRunQueryStatus::value);

    private final String value;

    GitHubCheckRunQueryStatus(final String value) {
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
    public static GitHubCheckRunQueryStatus of(final String value) {
        return VALUE_INDEX.require(value, "check run query status");
    }
}
