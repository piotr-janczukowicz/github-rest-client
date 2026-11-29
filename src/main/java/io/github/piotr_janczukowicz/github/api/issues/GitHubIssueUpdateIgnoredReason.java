package io.github.piotr_janczukowicz.github.api.issues;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubIssueUpdateIgnoredReason {
    ALREADY_APPLIED("already_applied"),
    ISSUE_ALREADY_CLOSED("issue_already_closed"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubIssueUpdateIgnoredReason> VALUE_INDEX =
            EnumUtils.index(GitHubIssueUpdateIgnoredReason.class, GitHubIssueUpdateIgnoredReason::value);

    private final String value;

    GitHubIssueUpdateIgnoredReason(final String value) {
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
    public static GitHubIssueUpdateIgnoredReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
