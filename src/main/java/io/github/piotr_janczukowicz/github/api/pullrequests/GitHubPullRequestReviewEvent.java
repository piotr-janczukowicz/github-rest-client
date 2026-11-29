package io.github.piotr_janczukowicz.github.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubPullRequestReviewEvent {
    APPROVE("APPROVE"),
    REQUEST_CHANGES("REQUEST_CHANGES"),
    COMMENT("COMMENT");

    private static final EnumUtils.ValueIndex<GitHubPullRequestReviewEvent> VALUE_INDEX =
            EnumUtils.index(GitHubPullRequestReviewEvent.class, GitHubPullRequestReviewEvent::value);

    private final String value;

    GitHubPullRequestReviewEvent(final String value) {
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
    public static GitHubPullRequestReviewEvent of(final String value) {
        return VALUE_INDEX.require(value, "pull request review event");
    }
}
