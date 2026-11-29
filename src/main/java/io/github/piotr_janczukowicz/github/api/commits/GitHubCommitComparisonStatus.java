package io.github.piotr_janczukowicz.github.api.commits;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubCommitComparisonStatus {
    DIVERGED("diverged"),
    AHEAD("ahead"),
    BEHIND("behind"),
    IDENTICAL("identical"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubCommitComparisonStatus> VALUE_INDEX =
            EnumUtils.index(GitHubCommitComparisonStatus.class, GitHubCommitComparisonStatus::value);

    private final String value;

    GitHubCommitComparisonStatus(final String value) {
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
    public static GitHubCommitComparisonStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
